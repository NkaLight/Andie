# _Welcome to our **project Andie**, a non-destructive image editor._

# User Manual:
The main use of this program is to give you the ability to non-destructively edit an image with the option of just exporting it as a png file.
## In the Menubar you have a series of buttons which all perform their own features respectively these buttons include:

**NB**: When you hover over buttons a brief description of what the button does will pop-up.
### <br> 1. File:
 - will include button of the JMenuBar under File here.
###  <br>2. Edit:
### <br>3. View:
### <br>4. Filter:
 - All filters apply to selected pixels in the image. (All if no selection)
 - Mean Filter
    - Takes the mean of pixel values in a square area defined by the radius which the user is asked for.
 - Sharpen Filter
    - For each pixel, this filter increaces the difference between it and it's directly adjacent neighbors.
 - Gaussian Blur Filter
    - Uses a Normalized Guassian Function to blur the image in a radius which the user is asker for.
 - Median Blur Filter
    - Takes the median of pixel values in a square area defined by the radius which the user is asked for.
 - Emboss Filter
    - A choice between 8 are given for the user to chose, the name is the location for where the filter takes the postive value, the direct opposite side is where the negative value it take. The output is the sum of these two pixel values. It is recomended to use the Negative adjustment to see the full difference.
 - Sobel Filter
    - A choice between 2 are given for the user to chose, vertical and horizontal. This finds the difference between oposing pixels and half of the pixels to either side. It is recomended to use the Negative adjustment to see the full difference.
 - Random Scattering
    - Replaces each pixel in the output image with a random pixel from within some radius of the original location.

### <br>4. Colour:
-  Please include buttons and a high-level description of the Color buttons here.
### <br>5. Language:
 - Please include buttons and high-level description of what each button does here. 
### <br>6. Transformations:
   - Transformations include Resize, Rotate, Flip and Crop. By default these will apply to the entire image unless a subimage is selected via the selection tool.
   - Resize
      - Default, for a given scalefactor, rescales the entire image to a new specified width and height.
      - Selection, scales from top left corner
   - Rotation, rotates the image by 90 degrees left or right, or 180 degrees, about its centre
   - Flip, flips the image over its x axis or y axis
   - Crop to selection, if a region is selection, crops image to only the selected region
### <br>7. Draw:
 - Note, select overides draw, you CANNOT DRAW while the select tool is activated.
 - This has 3 selections
 - Draw: Toggles the ability to draw.
 - Colours:
    - Has a 8 different default colours, Red, Green, Blue, Yellow, Magenta, Orange, Black, White.
    - Custom, a colour choser pop-up appears, where you may choose a colour by picking it's argb values.
 - Shapes:
    - Rectangle, sets the draw tool to be a rectangle.
    - Oval, sets the draw tool to be an oval.
    - Line, sets the draw tool to be a line.
    - Pencil, sets the draw tool to draw free hand following the mouse. (Hold click to start, release to end.)
    - Fill, makes the draw tool fill the rectange and oval shapes with the colour picked. 
### <br>8. Select:
 - Note, select overides draw, you CANNOT DRAW while the select tool is activated.
 - Select toggles the ability to select an area, this area makes Filters, Colour Adjustments and Transformations only apply to inside the area selected.
 ### <br>8. Macros:
 - Please provide a high-level description of what this feature does here.


## Contributions
Ryan- Sharpen Filter, Median Filter, Gaussian Blur Fliter, Emboss Filter, Sobel Filer, Custom Colour Picker, Unit Test Implementation, Multilingual Support.

Harrison - Transformations, Selection, Filter Selection Implementation, Transformation Selection Implementation, Drawing Functionalities

Owethu - Multilingual Support, Image Export

Emanuel - Exception Handling, Other Usability Error Avoidance/Prevention

Calan - Image Inversion, Colour Channel Cycling

## How code was tested
Unit tests were made for the Gaussian Blur Filter
Other features were tested by implementing them and visually comparing the operations to out estimation of the expected output.
Errors were identified after manually testing each feature with actions normal or abnormal, and rectified with code and re-testing.

## List of known bugs/issues
1) Median Filter - On even array size, the 'median' is not the mean of the 2 centre values but the value on the left (Very Minor)

2) Exit - Currently forces user to Save As if user presses exit button without saving changes, rather than saving the image normally (Minor)

3) Multilingual support - The program does not update the JMenuBar with updated preferences, but user has to restart the program to get the updated JMenuBar (minor).

4) Export image - Currently the program crashes when attempting to save in another directory other than the home directory.(Major)

5) Open Image - When opening another image while currently editing an image, does not save any changes made to the image. (Minor)
