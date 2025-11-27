"""
GIF animation handling for CoolLEDux SDK.

Equivalent to GIF handling in ImageUtils.java
"""

from typing import List, Optional
from PIL import Image
from dataclasses import dataclass
from ..core.logger import SdkLogger
from ..core.exceptions import ImageProcessingError

# Compatibility for different Pillow versions
try:
    # Pillow 10.0.0+
    RESAMPLE_FILTER = Image.Resampling.LANCZOS
except AttributeError:
    # Pillow < 10.0.0
    RESAMPLE_FILTER = Image.LANCZOS


@dataclass
class AnimationFrame:
    """Single frame of an animation."""

    image: Image.Image
    duration_ms: int = 100  # Frame duration in milliseconds


class GifHandler:
    """Utilities for GIF animation handling."""

    @staticmethod
    def extract_frames(gif_path: str) -> List[AnimationFrame]:
        """Extract frames from a GIF file.

        Args:
            gif_path: Path to GIF file.

        Returns:
            List of AnimationFrame objects.
        """
        frames: List[AnimationFrame] = []
        try:
            gif = Image.open(gif_path)
            if gif.format != "GIF":
                SdkLogger.warning(f"File is not a GIF: {gif_path}")
                if gif.mode != "RGBA":
                    gif = gif.convert("RGBA")
                return [AnimationFrame(image=gif, duration_ms=100)]
            frame_index = 0
            while True:
                try:
                    duration = gif.info.get("duration", 100)
                    frame = gif.convert("RGBA")
                    frames.append(AnimationFrame(image=frame, duration_ms=duration))
                    frame_index += 1
                    gif.seek(frame_index)
                except EOFError:
                    break
            SdkLogger.info(f"Extracted {len(frames)} frames from GIF: {gif_path}")
            return frames
        except Exception as e:
            SdkLogger.error(f"Failed to extract GIF frames: {e}")
            raise ImageProcessingError(f"Failed to extract GIF frames: {e}") from e
    """Utilities for GIF animation handling."""

    @staticmethod
    def resize_gif_frames(
        frames: List[AnimationFrame], width: int, height: int, keep_aspect_ratio: bool = False
    ) -> List[AnimationFrame]:
        """Resize a list of frames.

        Args:
            frames: List of AnimationFrame objects.
            width: Target width.
            height: Target height.
            keep_aspect_ratio: Preserve aspect ratio and center if True.
        """
        if not frames:
            return []
        if width <= 0 or height <= 0:
            raise ValueError("Width and height must be positive")
        resized_frames: List[AnimationFrame] = []
        try:
            for frame in frames:
                if keep_aspect_ratio:
                    orig_w, orig_h = frame.image.size
                    scale = min(width / orig_w, height / orig_h)
                    new_w = int(orig_w * scale)
                    new_h = int(orig_h * scale)
                    resized_image = frame.image.resize((new_w, new_h), RESAMPLE_FILTER)
                    canvas = Image.new("RGBA", (width, height), (0, 0, 0, 0))
                    offset_x = (width - new_w) // 2
                    offset_y = (height - new_h) // 2
                    canvas.paste(resized_image, (offset_x, offset_y))
                    final_image = canvas
                else:
                    final_image = frame.image.resize((width, height), RESAMPLE_FILTER)
                resized_frames.append(AnimationFrame(image=final_image, duration_ms=frame.duration_ms))
            SdkLogger.debug(f"Resized {len(resized_frames)} frames to {width}x{height} (keep_aspect_ratio={keep_aspect_ratio})")
            return resized_frames
        except Exception as e:
            SdkLogger.error(f"Failed to resize GIF frames: {e}")
            raise ImageProcessingError(f"Failed to resize GIF frames: {e}") from e
        """
        Resize a GIF to specified dimensions.

        Args:
            input_path: Path to the input GIF file.
            output_path: Path to save the resized GIF file.
            width: Desired width for the GIF.
            height: Desired height for the GIF.

        Returns:
            True if successful, False otherwise.
        """
        try:
            frames = GifHandler.extract_frames(input_path)
            if not frames:
                SdkLogger.error(f"No frames extracted from {input_path} for resizing.")
                return False

            resized_frames = []
            for frame in frames:
                resized_image = frame.image.resize((width, height), RESAMPLE_FILTER)
                resized_frames.append(
                    AnimationFrame(image=resized_image, duration_ms=frame.duration_ms)
                )

            return GifHandler.create_gif(resized_frames, output_path)

        except Exception as e:
            SdkLogger.error(f"Failed to resize GIF {input_path}: {e}")
            return False

    @staticmethod
    def create_gif(frames: List[AnimationFrame], output_path: str) -> bool:
        """
        Create a GIF from a list of AnimationFrame objects.

        Args:
            frames: List of AnimationFrame objects.
            output_path: Path to save the created GIF.

        Returns:
            True if successful, False otherwise.
        """
        if not frames:
            SdkLogger.error("No frames provided to create GIF.")
            return False

        try:
            # The first frame is used to initialize the GIF
            first_frame_image = frames[0].image

            # Prepare subsequent frames and their durations
            append_images = []
            durations = []
            for frame in frames:
                append_images.append(frame.image)
                durations.append(frame.duration_ms)

            # Save the GIF
            first_frame_image.save(
                output_path,
                save_all=True,
                append_images=append_images[1:],  # Exclude the first frame as it's already saved
                duration=durations,
                loop=0,  # Loop indefinitely
                optimize=True,
            )
            SdkLogger.info(f"Successfully created GIF: {output_path}")
            return True
        except Exception as e:
            SdkLogger.error(f"Failed to create GIF at {output_path}: {e}")
            return False


    @staticmethod
    def get_gif_dimensions(gif_path: str) -> Optional[tuple[int, int]]:
        """
        Get the dimensions (width, height) of a GIF file.

        Args:
            gif_path: Path to the GIF file.

        Returns:
            A tuple (width, height) if successful, None otherwise.
        """
        try:
            with Image.open(gif_path) as img:
                if img.format == "GIF":
                    return img.width, img.height
                else:
                    SdkLogger.warning(f"File is not a GIF: {gif_path}")
                    return None
        except Exception as e:
            SdkLogger.error(f"Failed to get GIF dimensions for {gif_path}: {e}")
            return None




    @staticmethod
    def get_frame_count(gif_path: str) -> int:
        """
        Get number of frames in GIF.

        Args:
            gif_path: Path to GIF file

        Returns:
            Number of frames or 0 if error
        """
        try:
            gif = Image.open(gif_path)

            if gif.format != "GIF":
                return 1

            frame_count = 0
            while True:
                try:
                    frame_count += 1
                    gif.seek(frame_count)
                except EOFError:
                    break

            return frame_count

        except Exception as e:
            SdkLogger.error(f"Failed to get frame count: {e}")
            return 0

    @staticmethod
    def get_gif_info(gif_path: str) -> Optional[dict]:
        """
        Get information about GIF.

        Args:
            gif_path: Path to GIF file

        Returns:
            Dictionary with GIF info or None if error
        """
        try:
            gif = Image.open(gif_path)

            info = {
                "path": gif_path,
                "format": gif.format,
                "size": gif.size,
                "width": gif.width,
                "height": gif.height,
                "frame_count": GifHandler.get_frame_count(gif_path),
            }

            # Get first frame duration
            if gif.format == "GIF":
                info["duration"] = gif.info.get("duration", 100)

            return info

        except Exception as e:
            SdkLogger.error(f"Failed to get GIF info: {e}")
            return None

    @staticmethod
    def optimize_gif(
        input_path: str, output_path: str, max_colors: int = 256
    ) -> bool:
        """
        Optimize GIF file size.

        Args:
            input_path: Path to input GIF
            output_path: Path to save optimized GIF
            max_colors: Maximum colors to use

        Returns:
            True if successful, False otherwise
        """
        try:
            frames = GifHandler.extract_frames(input_path)

            if not frames:
                return False

            # Optimize each frame
            optimized_frames = []
            for frame in frames:
                # Convert to palette mode for optimization
                optimized = frame.image.convert("P", palette=Image.Palette.ADAPTIVE, colors=max_colors)
                optimized_frames.append(
                    AnimationFrame(image=optimized, duration_ms=frame.duration_ms)
                )

            # Save optimized GIF
            return GifHandler.create_gif(optimized_frames, output_path)

        except Exception as e:
            SdkLogger.error(f"Failed to optimize GIF: {e}")
            return False
