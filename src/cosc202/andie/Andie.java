package cosc202.andie;
import java.awt.*;
import javax.swing.*;
import java.util.ResourceBundle;

import javax.imageio.ImageIO;
import javax.swing.event.ChangeListener;

import javax.swing.event.ChangeEvent;

/**
 * <p>
 * Main class for A Non-Destructive Image Editor (ANDIE).
 * </p>
 * 
 * <p>
 * This class is the entry point for the program.
 * It creates a Graphical User Interface (GUI) that provides access to various image editing and processing operations.
 * </p>
 * 
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @author Steven Mills
 * @version 1.0
 * 
 * 
 */
public class Andie {

    /**The language the program is currently using.*/
    public static Language language = new Language();

    /**Declare and intialise the ResourceBundle lan so it is accessible from other classes. */
    public static ResourceBundle lan = language.getLanBundle();

    /**The imagePanel where the image will be displayed while the user is editing it*/
    public static ImagePanel imagePanel;

    /**
     * <p>
     * Made the JFrame frame accessible throught this class, for the functionality of the createPopupPanel so 
     * that the frame can be the parent class and the pop up panel is within the frame.
     * </p>  
     * */
    private static JFrame frame;


    /**
     * 
     * <p>
     * Launches the main GUI for the ANDIE program.
     * </p>
     * 
     * <p>
     * This method sets up an interface consisting of an active image (an {@code ImagePanel})
     * and various menus which can be used to trigger operations to load, save, edit, etc. 
     * These operations are implemented {@link ImageOperation}s and triggered via
     * {@code ImageAction}s grouped by their general purpose into menus.
     * </p>
     * 
     * @see ImagePanel
     * @see ImageAction
     * @see ImageOperation
     * @see FileActions
     * @see EditActions
     * @see ViewActions
     * @see FilterActions
     * @see ColourActions
     * 
     * @throws Exception if something goes wrong.
     */
    private static void createAndShowGUI() throws Exception {
        // Set up the main GUI frame
        frame = new JFrame("ANDIE");
        if(lan.getString("set_language").equalsIgnoreCase("English")){
            frame.setMinimumSize(new Dimension(600, 600));
        }else{
            frame.setMinimumSize(new Dimension(700, 600));
        }
        

        Image image = ImageIO.read(Andie.class.getClassLoader().getResource("icon.png"));
        frame.setIconImage(image);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // The main content area is an ImagePanel
        imagePanel = new ImagePanel();
        ImageAction.setTarget(imagePanel);
        JScrollPane scrollPane = new JScrollPane(imagePanel);
        frame.add(scrollPane, BorderLayout.CENTER);

        /** Colour theme for Panel and frame mucking around **/
        // Color frameBackgroundColour = new Color(35, 35, 35, 255);
        // Color frameBackgroundColour2 = new Color(35, 35, 35, 230);
        // imagePanel.setBackground(frameBackgroundColour);
        // imagePanel.setBorder(BorderFactory.createLineBorder(frameBackgroundColour2, 1, true));
        // scrollPane.setBorder(BorderFactory.createLineBorder(frameBackgroundColour, 1, true));

        /** Creates a toolbar, the action associated with toolbar, and adds it to the frame **/
        ToolbarActions toolbarActions = new ToolbarActions();
        JToolBar toolbar = toolbarActions.createJToolBar();
        toolbar.setVisible(false);
        frame.add(toolbar, BorderLayout.PAGE_START);
        // frame.add(toolbar, BorderLayout.LINE_START);       

        // Add in menu and toolbar for various types of action the user may perform.
        JMenuBar menuBar = new JMenuBar();

        /** Change menubar colour **/
        // menuBar.setBackground(frameBackgroundColour);
        // menuBar.setBorder(BorderFactory.createLineBorder(frameBackgroundColour2, 3, true));

        // File menus are pretty standard, so things that usually go in File menus go here.
        FileActions fileActions = new FileActions();
        menuBar.add(fileActions.createMenu());

        // Likewise Edit menus are very common, so should be clear what might go here.
        EditActions editActions = new EditActions();
        menuBar.add(editActions.createMenu());

        // View actions control how the image is displayed, but do not alter its actual content
        ViewActions viewActions = new ViewActions();
        menuBar.add(viewActions.createMenu());

        // Filters apply a per-pixel operation to the image, generally based on a local window
        FilterActions filterActions = new FilterActions();
        menuBar.add(filterActions.createMenu());

        // Actions that affect the representation of colour in the image
        ColourActions colourActions = new ColourActions(/*toolbarActions*/);
        menuBar.add(colourActions.createMenu());

        //Testing menu items, UI logic
        LanguageActions lanActions = new LanguageActions();
        menuBar.add(lanActions.createMenu());

        //Transformations: resize, flip, rotate
        TransformationActions transActions = new TransformationActions();
        menuBar.add(transActions.createJMenu());

        //Toolbar Actions: any of the listed actions that are frequently used.
        menuBar.add(toolbarActions.createToolbarButton());

        /** changing toolbar colours **/
        // toolbar.setBackground(frameBackgroundColour);
        // toolbar.setBorder(BorderFactory.createLineBorder(frameBackgroundColour, 1, true));

        //Adds drawing panel to menubar
        DrawActions drawActions = new DrawActions();
        menuBar.add(drawActions.createJMenu());

        //Adds select JCheckBox to menubar
        SelectionActions selectActions = new SelectionActions();
        menuBar.add(selectActions.creatJCheckBox());

        MacrosActions macrosActions = new MacrosActions();
        menuBar.add(macrosActions.createMenu());

        
        frame.setJMenuBar(menuBar);
        //frame.add(toolbarActions.createJToolBar());
        frame.pack();
        frame.setSize(new Dimension(500, 600));
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

    }
    /**
     * <p>
     *  The method creates a Popup panel which within the JFrame frame, 
     *  it dynamically renders JOptionPane based on a number of parameters
     * </p>
     * <p>
     * Documentation for JOptionPan: https://docs.oracle.com/javase%2F7%2Fdocs%2Fapi%2F%2F/javax/swing/JOptionPane.html#INFORMATION_MESSAGE
     * </p>
     *
     * @param title 
     * @param message 
     * @param category 
    */
    public static int createPopupPanel(String title, String message, String category){
        /**
         * <p>
         * Dynamically insert optionType based on the string category, and also the button text based on the language.
         * </p>
         * @return JPanel which will be used 
         */
        switch (category) {
            case "information":
                return JOptionPane.showOptionDialog(frame, message, title, JOptionPane.DEFAULT_OPTION, 
                                            JOptionPane.INFORMATION_MESSAGE, null,
                                            new Object[]{lan.getString("ok")}, null);
                                            
            case "error":
            return JOptionPane.showOptionDialog(frame, message, title, JOptionPane.DEFAULT_OPTION, 
                JOptionPane.WARNING_MESSAGE, null,
                new Object[]{lan.getString("ok")}, null); 
            default:
            

            case "option":
                return JOptionPane.showOptionDialog(frame, message, title, JOptionPane.OK_CANCEL_OPTION, 
                JOptionPane.WARNING_MESSAGE, null,
                new Object[]{lan.getString("ok"), lan.getString("cancel")}, null);
        }
    }
    /**
     * <p>
     * The method creates and returns a slider panel
     * </p>
     * @author Nkanyiso Owethu Ndlovu
     * @version 1.0
     * 
     * <p>
     * Documentation link for changeListener class https://docs.oracle.com/en/java/javase/17/docs/api/java.desktop/javax/swing/event/ChangeListener.html#stateChanged(javax.swing.event.ChangeEvent)
     * </p>
     * 
     * @param min Minimum value of the slider
     * @param max Maxmimum value of the slider.
     * @param initVal Initial value of the slider.
     * @param sliderLabel The Text label of the slider.
     * @return
     */
    public static JPanel createSliderPanel(int min, int max, int initVal, String sliderLabel){
        JSlider slider = new JSlider(min, max, initVal);
        String label = sliderLabel + ": ";
        JLabel valLabel = new JLabel(label +  slider.getValue());
        slider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e){
                valLabel.setText(label + slider.getValue() );
            }
        });

        JPanel panel = new JPanel();
        panel.add(valLabel);
        panel.add(slider);
        return panel;

    }

    /**
     * <p>
     * Method makes the Languge object which was just created accesible 
     * </p>
     * @return Languge object
     */
    public static Language getLanguage(){
        return language;
    }

    /**
     * <p>
     * Main entry point to the ANDIE program.
     * </p>
     * 
     * <p>
     * Creates and launches the main GUI in a separate thread.
     * As a result, this is essentially a wrapper around {@code createAndShowGUI()}.
     * </p>
     * 
     * @param args Command line arguments, not currently used
     * @throws Exception If something goes awry
     * @see #createAndShowGUI()
     */

     
    public static void main(String[] args) throws Exception {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    createAndShowGUI();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    System.exit(1);
                }
            }
        });
    }
}

