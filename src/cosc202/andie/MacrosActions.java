package cosc202.andie;

//NEED TO GO AND CHANGE ALL THE COMMENTS - Calan
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.awt.Rectangle;

/**
 * <p>
 * Actions provided by the File menu.
 * </p>
 * 
 * <p>
 * The File menu is very common across applications,
 * and there are several items that the user will expect to find here.
 * Opening and saving files is an obvious one, but also exiting the program.
 * </p>
 * 
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 * 
 * @author Steven Mills
 * @version 1.0
 */
public class MacrosActions {

    /** A list of actions for the File menu. */
    protected ArrayList<Action> actions;

    /*
     * Initializing the resource bundle by getting the resource bundle from the
     * Andie class
     */
    private ResourceBundle lan = Andie.lan;
    Action startStop;
    private boolean active = false;
    /**
     * <p>
     * Create a set of Macros menu actions.
     * </p>
     */
    public MacrosActions() {
        actions = new ArrayList<Action>();
        startStop = new MacrosStartStopAction(lan.getString("start_recording"), null,
                lan.getString("start_recording_desc"), Integer.valueOf(KeyEvent.VK_T));
        actions.add(new MacrosOpenAction(lan.getString("open_macros"), null,
                lan.getString("open_macros_desc"), Integer.valueOf(KeyEvent.VK_O)));
        actions.add(new MacrosSaveAsAction(lan.getString("save_macros"), null,
                lan.getString("save_macros_desc"), Integer.valueOf(KeyEvent.VK_S)));
        actions.add(startStop);
        actions.add(new MacrosClearAction(lan.getString("clear_macros"), null,
                lan.getString("clear_macros_desc"), Integer.valueOf(KeyEvent.VK_C), startStop));
    }

    /**
     * <p>
     * Create a menu containing the list of File actions.
     * </p>
     * 
     * @return The File menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(lan.getString("macros"));

        for (Action action : actions) {
            fileMenu.add(new JMenuItem(action));
        }

        return fileMenu;
    }

    /**
     * <p>
     * Action to open an image from file.
     * </p>
     * 
     * @see EditableImage#applyMacros(String)
     */
    public class MacrosOpenAction extends ImageAction {

        /**
         * <p>
         * Create a new file-open action.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacrosOpenAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);

            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
        }

        /**
         * <p>
         * Callback for when the file-open action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the FileOpenAction is triggered.
         * It prompts the user to select a file and opens it as an image.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {

            JFileChooser fileChooser = new JFileChooser();
            FileNameExtensionFilter opsFilter = new FileNameExtensionFilter("OPS image operations files", "ops");
            fileChooser.setFileFilter(opsFilter);
            fileChooser.setDialogTitle(lan.getString("open")); // found this method at
                                                                                   // https://docs.oracle.com/javase%2F7%2Fdocs%2Fapi%2F%2F/javax/swing/JFileChooser.html#showOpenDialog(java.awt.Component)
            int result = fileChooser.showOpenDialog(target);
            // See if you can make it say Apply Macros on the button
            if (result == JFileChooser.APPROVE_OPTION) {

                try {
                    
                    String macrosFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    //System.out.println("Yes hey");
                    target.getImage().applyMacros(macrosFilepath);//Works now

                } catch (Exception ex) {

                    ErrorHandling.wrongFileTypeError();

                }
            }

            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to save an image to a new file location.
     * </p>
     * 
     * @see EditableImage#saveMacrosAs(String)
     */
    public class MacrosSaveAsAction extends ImageAction {

        /**
         * <p>
         * Create a new file-save-as action.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacrosSaveAsAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);

            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
        }

        /**
         * <p>
         * Callback for when the file-save-as action is triggered.
         * </p>
         * 
         * <p>
         * This method is called whenever the FileSaveAsAction is triggered.
         * It prompts the user to select a file and saves the image to it.
         * </p>
         * 
         * @param e The event triggering this callback.
         */
        public void actionPerformed(ActionEvent e) {
            //Ensure that user cannot save empty macros
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle(lan.getString("save"));// Save macros
            int result = fileChooser.showSaveDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {

                try {

                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    target.getImage().saveMacrosAs(imageFilepath);

                } catch (Exception ex) {

                    ErrorHandling.badSaveTypeError();

                }
            }
        }

    }

    public class MacrosStartStopAction extends ImageAction {
        /**
         * <p>
         * Create a new file-save-as action.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacrosStartStopAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);

            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
        }

        public void actionPerformed(ActionEvent e) {
            active = !active;
            if (active) {//If you want to, one can try and add play/pause icons to these things.
                putValue(NAME, lan.getString("stop_recording"));
                //Figure out how to dynamically change name <- Done!
                
            } else{
                putValue(NAME, lan.getString("resume_recording"));
            }
            target.getImage().startStopMacros();
        }
    }

    public class MacrosClearAction extends ImageAction {
        /**Access to the startStop action to enable dynamic lable changing to it from this action */
        private Action startStop = null;
        /**
         * <p>
         * Create a new file-save-as action.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacrosClearAction(String name, ImageIcon icon, String desc, Integer mnemonic, Action startStop) {
            super(name, icon, desc, mnemonic);

            if(mnemonic != null){

                putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));

            }
            this.startStop = startStop;//If there's a better way to do this please let Calan know
        }

        public void actionPerformed(ActionEvent e) {
            if (!active) {
                startStop.putValue(NAME, lan.getString("start_recording"));
                //If recording is stopped then cleared, no "Resuming", you're starting anew.
            } else{
                //If recording while clearing, bring up a warning
            }
            target.getImage().clearMacros();
        }
    }
}