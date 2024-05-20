package cosc202.andie;
import cosc202.andie.Andie;
import java.util.*;
import java.awt.Dimension;
import java.awt.event.*;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.*;


/**
 * <p>
 * Actions provided by the Colour menu.
 * </p>
 * 
 * <p>
 * The Colour menu contains actions that affect the colour of each pixel directly 
 * without reference to the rest of the image.
 * This includes conversion to greyscale in the sample code, but more operations will need to be added.
 * </p>
 * 
 * <p> 
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @author Steven Mills
 * @version 1.0
 */
public class ColourActions {

    /*Get the resource bundle from the Andie class */
    private ResourceBundle lan = Andie.lan;

    /** A list of actions for the Colour menu. */
    protected ArrayList<Action> actions;

    //ToolbarActions toolbarActions;
    
    /**
     * <p>
     * Create a set of Colour menu actions.
     * </p>
     */
    public ColourActions(/*ToolbarActions toolbarActions*/) {
        //this.toolbarActions = toolbarActions;
        actions = new ArrayList<Action>();
        actions.add(new ConvertToGreyAction(lan.getString("greyscale"), null, lan.getString("greyscale_description"), Integer.valueOf(KeyEvent.VK_G)));
        actions.add(new ImageInversionAction(lan.getString("image_inversion"), null, lan.getString("image_inversion_desc"), Integer.valueOf(KeyEvent.VK_I)));
        actions.add(new ColorChannelCycleAction(lan.getString("color_chanel_cycle"), null, lan.getString("color_chanel_cycle_desc"), Integer.valueOf(KeyEvent.VK_C)));
        actions.add(new BlockAveragingAction(lan.getString("block_average"), null, lan.getString("block_average_desc"), Integer.valueOf(KeyEvent.VK_M)));
        actions.add(new BrightnessAdjustmentAction(lan.getString("brightness_adjustment"), null,lan.getString("brightness_adjustment_desc"), Integer.valueOf(KeyEvent.VK_B)));
        actions.add(new ContrastAdjustmentAction(lan.getString("contrast_adjustment"), null,lan.getString("contrast_adjustment_desc"),Integer.valueOf(KeyEvent.VK_R)));
        //toolbarActions.actions.add(new ConvertToGreyAction("qwertyuiop", null, lan.getString("greyscale_description"), null));
    }

    /**
     * <p>
     * Create a menu containing the list of Colour actions.
     * </p>
     * 
     * @return The colour menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(lan.getString("colour"));

        for(Action action: actions) {
            fileMenu.add(new JMenuItem(action));
        }

        return fileMenu;
    }

    /**
     * <p>
     * Action to convert an image to greyscale.
     * </p>
     * 
     * @see ConvertToGrey
     */
    public class ConvertToGreyAction extends ImageAction {

        /**
         * <p>
         * Create a new convert-to-grey action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        ConvertToGreyAction(String name, ImageIcon icon, String desc, Integer mnemonic) {

            super(name, icon, desc, mnemonic);
            if(mnemonic != null){
            
                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
            
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the ConvertToGreyAction is triggered.
         * It changes the image to greyscale.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new ConvertToGrey(target.selected));
            target.repaint();
            target.getParent().revalidate();
            //System.out.println(e.getActionCommand());
        }

    }
        /**
     * <p>
     * Action to convert an image to its inverse.
     * </p>
     * 
     * @see ImageInversion
     */

    public class ImageInversionAction extends ImageAction {

        /**
         * <p>
         * Create a new image-inversion action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        ImageInversionAction(String name, ImageIcon icon, String desc, Integer mnemonic) {

            super(name, icon, desc, mnemonic);
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

        }

        /**
         * <p>
         * Callback for when the image-inversion action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the ImageInversionAction is triggered.
         * It changes the image to its inverse.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new ImageInversion(target.selected));
            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to convert an image to its inverse.
     * </p>
     * 
     * @see ColorChannelCycle
     */

     public class ColorChannelCycleAction extends ImageAction {

        /**
         * <p>
         * Create a new color-channel-cycle action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        ColorChannelCycleAction(String name, ImageIcon icon, String desc, Integer mnemonic) {

            super(name, icon, desc, mnemonic);
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

        }

        /**
         * <p>
         * Callback for when the color-channel-cycle action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the ColorChannelCycleAction is triggered.
         * It swaps the color channels of the image in a direction of user choice.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {
            String[] directions = {"r->g->b->r","r<-g<-b<-r",lan.getString("swap") + " " + lan.getString("green") + " " + lan.getString("and") + " " + lan.getString("blue"),lan.getString("swap") + " " + lan.getString("red") + " " + lan.getString("and") + " " + lan.getString("green"),lan.getString("swap") + " " + lan.getString("red") + " " + lan.getString("and") + " " + lan.getString("blue"), lan.getString("cancel")};
            int option = JOptionPane.showOptionDialog(null, lan.getString("color_chanel_cycle_message"), lan.getString("color_chanel_cycle_title"), JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, directions, null);
            System.out.println(option);
            if (option == 5 || option == -1) {
                return;
            }
            target.getImage().apply(new ColorChannelCycle(option,target.selected));
            target.repaint();
            target.getParent().revalidate();
        }

    }
    /**
     * <p>
     * Action to convert an image to Rectangular blocks.
     * </p>
     * 
     * @see BlockAveraging
     */
    public class BlockAveragingAction extends ImageAction {

        /**
         * <p>
         * Create a new BlockAveraging action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        BlockAveragingAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
        }

        /**
         * <p>
         * Callback for when the BlockAveraging action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the BlockAveragingAction is triggered.
         * It converts the image to blocks of size specified by the input
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {
            SpinnerNumberModel height = new SpinnerNumberModel(1, 1, 200, 1);
            SpinnerNumberModel width = new SpinnerNumberModel(1, 1, 200, 1);
            JSpinner heightSpinner = new JSpinner(height);
            JSpinner widthSpinner = new JSpinner(width);
            Object[] choosers = {lan.getString("select_height"),heightSpinner,lan.getString("select_width"),widthSpinner};
            Object[] options = {lan.getString("ok"), lan.getString("cancel")};
            //String[] directions = {"r->g->b->r","r<-g<-b<-r","Swap green and blue","Swap red and green","Swap red and blue", lan.getString("cancel")};
            int option = JOptionPane.showOptionDialog(null, choosers, lan.getString("height_and_width_title"), JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, null);
            if (option == 1 || option == -1) {
                return;
            }
            int chosenHeight = height.getNumber().intValue();
            int chosenWidth = width.getNumber().intValue();
            target.getImage().apply(new BlockAveraging(chosenWidth,chosenHeight,target.selected));
            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to convert adjust image brightness
     * </p>
     * 
     * @see BrightnessAdjustment
     */

     public class BrightnessAdjustmentAction extends ImageAction {

        /**
         * <p>
         * Create a new brightness-adjustment action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        BrightnessAdjustmentAction(String name, ImageIcon icon, String desc, Integer mnemonic) {

            super(name, icon, desc, mnemonic);

            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }

        }

        /**
         * <p>
         * Callback for when the brightness-adjustment action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the BrightnessAdjustmentAction is triggered.
         * It adjusts the red, green, blue chanels to change the brightness of an image.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {

            int  cb = 0; // change in brightness is set to zero initially.

            JPanel panel = new JPanel();
            JSlider slider = new JSlider(-50, 50, -50);
            JLabel sValue = new JLabel(lan.getString("brightness") + ": " + slider.getValue() + "%");// label the sliderValue
            slider.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    sValue.setText(lan.getString("brightness") + ": " + slider.getValue() + "%"); // Update label with current value
            }
            });
            panel.add(sValue);
            panel.add(slider);

            Object[] options = {lan.getString("ok"), lan.getString("cancel")};

            int option = JOptionPane.showOptionDialog(
                null,
                panel,
                lan.getString("brightness") + ":",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                50);

            if(option == 0){ //apply the operation to the image only if the "okay" button is clicked.
                cb = slider.getValue();
                target.getImage().apply(new BrightnessAdjustment(cb,target.selected));
                target.repaint();
                target.getParent().revalidate();
            }
        }
    }
    /**
     * <p>
     * Action to adjust image contrast
     * </p>
     * 
     * @see ContrastAdjustment
     */

     public class ContrastAdjustmentAction extends ImageAction {

        /**
         * <p>
         * Create a new contrast-adjustment action.
         * </p>
         * 
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action  (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
         */
        ContrastAdjustmentAction(String name, ImageIcon icon, String desc, Integer mnemonic) {

            super(name, icon, desc, mnemonic);
            
            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }

        }

        /**
         * <p>
         * Callback for when the constrast-adjustment action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the ContrastAdjustmentAction is triggered.
         * It adjust the red, green, blue chanels to change the contrast of an image
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {

            int c = 0;
            JPanel panel = new JPanel();
            JSlider slider = new JSlider(-50, 50, -50);

            JLabel sValue = new JLabel(lan.getString("contrast") + ": " + slider.getValue() + "%");// label the sliderValue
            slider.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    sValue.setText(lan.getString("contrast") + ": " + slider.getValue() + "%"); // Update label with current value
            }
            });
            panel.add(sValue);
            panel.add(slider);

            Object[] options = {lan.getString("ok"), lan.getString("cancel")};

            int option = JOptionPane.showOptionDialog(
                null,
                panel,
                lan.getString("contrast") + ":",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                50);

            if(option == 0){ //apply the operation to the image only if the "okay" button is clicked.
                c = slider.getValue();
                target.getImage().apply(new BrightnessAdjustment(c,target.selected));
                target.repaint();
                target.getParent().revalidate();
            };
        }
    }
}
