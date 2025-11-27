"""
Image processing utilities for CoolLEDux SDK.

Equivalent to ImageUtils.java - Image loading, scaling, and conversion.
"""

from typing import List, Optional, Tuple
from PIL import Image
from ..models.display_items import DrawItem
from ..utils.color_utils import ColorUtils
from ..core.logger import SdkLogger
from ..core.exceptions import ImageProcessingError

# Compatibility for different Pillow versions
try:
    # Pillow 10.0.0+
    RESAMPLE_FILTER = Image.Resampling.LANCZOS
except AttributeError:
    # Pillow < 10.0.0
    RESAMPLE_FILTER = Image.LANCZOS


class ImageProcessor:
    """Utilities for image processing operations."""

    @staticmethod
    def load_image(image_path: str) -> Optional[Image.Image]:
        """
        Load image from file.

        Args:
            image_path: Path to image file

        Returns:
            PIL Image object or None if failed
        """
        try:
            image = Image.open(image_path)
            # Convert to RGBA if necessary
            if image.mode != "RGBA":
                image = image.convert("RGBA")
            SdkLogger.info(f"Loaded image: {image_path} ({image.size})")
            return image
        except Exception as e:
            SdkLogger.error(f"Failed to load image {image_path}: {e}")
            return None

    @staticmethod
    def resize_with_aspect_ratio(
        image: Image.Image, max_width: int, max_height: int
    ) -> Image.Image:
        """
        Resize image maintaining aspect ratio.

        Equivalent to Java's resizeWithAspectRatio(Bitmap, int, int)

        Args:
            image: PIL Image object
            max_width: Maximum width
            max_height: Maximum height

        Returns:
            Resized image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        original_width, original_height = image.size

        if original_width == max_width and original_height == max_height:
            return image

        aspect_ratio = original_width / original_height
        new_width = max_width
        new_height = max_height
        if original_width > original_height:
            new_height = int(max_width / aspect_ratio)
        else:
            new_width = int(max_height * aspect_ratio)

        # Resize
        resized = image.resize((new_width, new_height), RESAMPLE_FILTER)
        SdkLogger.debug(
            f"Resized image from {image.size} to {resized.size} (aspect ratio preserved)"
        )
        return resized

    @staticmethod
    def get_scaled_bitmap(
        image: Image.Image, columns: int, rows: int
    ) -> Image.Image:
        """
        Scale image to exact dimensions.

        Equivalent to Java's getScaledBitmap(Bitmap, int, int)

        Args:
            image: PIL Image object
            columns: Target width
            rows: Target height

        Returns:
            Scaled image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        if image.width == columns and image.height == rows:
            return image

        if columns <= 0 or rows <= 0:
            raise ValueError("Columns and rows must be positive")

        scaled = image.resize((columns, rows), RESAMPLE_FILTER)
        SdkLogger.debug(f"Scaled image to {columns}x{rows}")
        return scaled

    @staticmethod
    def resize_image_with_aspect_ratio(
        image: Image.Image, columns: int, rows: int, keep_aspect_ratio: bool = False
    ) -> Image.Image:
        """
        Resize image to fit display dimensions.

        If keep_aspect_ratio is True, preserves aspect ratio and centers the image.
        If keep_aspect_ratio is False, stretches to fit exactly.

        For images with transparency, composites onto a black background before resizing
        to ensure proper alpha blending.

        Args:
            image: PIL Image object
            columns: Target width
            rows: Target height
            keep_aspect_ratio: Whether to preserve aspect ratio

        Returns:
            Resized image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        if columns <= 0 or rows <= 0:
            raise ValueError("Columns and rows must be positive")

        # Ensure image is in RGBA mode
        if image.mode != "RGBA":
            image = image.convert("RGBA")

        if keep_aspect_ratio:
            # Preserve aspect ratio and center
            orig_w, orig_h = image.size
            scale = min(columns / orig_w, rows / orig_h)
            new_w = int(orig_w * scale)
            new_h = int(orig_h * scale)

            # Composite onto black background before resizing to handle transparency properly
            bg = Image.new("RGBA", (orig_w, orig_h), (0, 0, 0, 255))
            bg.paste(image, (0, 0), image)
            resized_image = bg.resize((new_w, new_h), RESAMPLE_FILTER)

            # Create canvas and center the image
            canvas = Image.new("RGBA", (columns, rows), (0, 0, 0, 255))
            offset_x = (columns - new_w) // 2
            offset_y = (rows - new_h) // 2
            canvas.paste(resized_image, (offset_x, offset_y))
            final_image = canvas
            SdkLogger.debug(f"Resized image to {columns}x{rows} preserving aspect ratio")
        else:
            # Stretch to fit - composite onto black background first
            bg = Image.new("RGBA", image.size, (0, 0, 0, 255))
            bg.paste(image, (0, 0), image)
            final_image = bg.resize((columns, rows), RESAMPLE_FILTER)
            SdkLogger.debug(f"Resized image to {columns}x{rows} stretching to fit")

        return final_image

    @staticmethod
    def get_draw_items_from_image(image: Image.Image) -> List[DrawItem]:
        """
        Extract draw items from image.

        Converts image pixels to DrawItem objects.

        Equivalent to Java's getDrawItemsFromImage(Bitmap)

        Args:
            image: PIL Image object

        Returns:
            List of DrawItem objects
        """
        if not image:
            raise ImageProcessingError("Image is None")

        draw_items = []

        try:
            # Ensure RGBA
            if image.mode != "RGBA":
                image = image.convert("RGBA")

            width, height = image.size
            pixels = image.load()

            # Process each pixel
            for y in range(height):
                for x in range(width):
                    r, g, b, a = pixels[x, y]

                    # For LED displays, treat pixels with low alpha as black/off
                    # Use a threshold to avoid very faint pixels
                    if a < 32:  # Very transparent pixels are treated as off
                        color = 0x000000  # Black for transparent/low-alpha pixels
                    else:
                        # For semi-transparent pixels, blend with black background
                        if a < 255:
                            # Alpha blend with black background
                            alpha_factor = a / 255.0
                            r = int(r * alpha_factor)
                            g = int(g * alpha_factor)
                            b = int(b * alpha_factor)
                        color = (r << 16) | (g << 8) | b

                    # Create draw item
                    draw_item = DrawItem(
                        data="true",
                        color=color,
                        index=y * width + x,
                    )
                    draw_items.append(draw_item)

            SdkLogger.debug(f"Extracted {len(draw_items)} draw items from image")
            return draw_items

        except Exception as e:
            SdkLogger.error(f"Failed to extract draw items: {e}")
            raise ImageProcessingError(f"Failed to extract draw items: {e}") from e

    @staticmethod
    def rotate_image(image: Image.Image, degrees: int) -> Image.Image:
        """
        Rotate image by degrees.

        Equivalent to Java's rotateImage(Bitmap, int)

        Args:
            image: PIL Image object
            degrees: Rotation angle (0, 90, 180, 270)

        Returns:
            Rotated image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        # Normalize degrees
        degrees = degrees % 360

        if degrees == 0:
            return image
        elif degrees == 90:
            rotated = image.transpose(Image.Transpose.ROTATE_270)
        elif degrees == 180:
            rotated = image.transpose(Image.Transpose.ROTATE_180)
        elif degrees == 270:
            rotated = image.transpose(Image.Transpose.ROTATE_90)
        else:
            # For arbitrary angles, use rotate with expand
            rotated = image.rotate(degrees, expand=True)

        SdkLogger.debug(f"Rotated image by {degrees} degrees")
        return rotated

    @staticmethod
    def flip_horizontal(image: Image.Image) -> Image.Image:
        """
        Flip image horizontally.

        Args:
            image: PIL Image object

        Returns:
            Flipped image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        flipped = image.transpose(Image.Transpose.FLIP_LEFT_RIGHT)
        SdkLogger.debug("Flipped image horizontally")
        return flipped

    @staticmethod
    def flip_vertical(image: Image.Image) -> Image.Image:
        """
        Flip image vertically.

        Args:
            image: PIL Image object

        Returns:
            Flipped image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        flipped = image.transpose(Image.Transpose.FLIP_TOP_BOTTOM)
        SdkLogger.debug("Flipped image vertically")
        return flipped

    @staticmethod
    def crop_image(
        image: Image.Image, left: int, top: int, right: int, bottom: int
    ) -> Image.Image:
        """
        Crop image to specified region.

        Args:
            image: PIL Image object
            left: Left coordinate
            top: Top coordinate
            right: Right coordinate
            bottom: Bottom coordinate

        Returns:
            Cropped image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        cropped = image.crop((left, top, right, bottom))
        SdkLogger.debug(f"Cropped image to ({left}, {top}, {right}, {bottom})")
        return cropped

    @staticmethod
    def convert_to_grayscale(image: Image.Image) -> Image.Image:
        """
        Convert image to grayscale.

        Args:
            image: PIL Image object

        Returns:
            Grayscale image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        gray = image.convert("L")
        SdkLogger.debug("Converted image to grayscale")
        return gray

    @staticmethod
    def adjust_brightness(image: Image.Image, factor: float) -> Image.Image:
        """
        Adjust image brightness.

        Args:
            image: PIL Image object
            factor: Brightness factor (1.0 = no change, <1.0 = darker, >1.0 = brighter)

        Returns:
            Adjusted image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        from PIL import ImageEnhance

        enhancer = ImageEnhance.Brightness(image)
        adjusted = enhancer.enhance(factor)
        SdkLogger.debug(f"Adjusted brightness by factor {factor}")
        return adjusted

    @staticmethod
    def adjust_contrast(image: Image.Image, factor: float) -> Image.Image:
        """
        Adjust image contrast.

        Args:
            image: PIL Image object
            factor: Contrast factor (1.0 = no change)

        Returns:
            Adjusted image
        """
        if not image:
            raise ImageProcessingError("Image is None")

        from PIL import ImageEnhance

        enhancer = ImageEnhance.Contrast(image)
        adjusted = enhancer.enhance(factor)
        SdkLogger.debug(f"Adjusted contrast by factor {factor}")
        return adjusted
