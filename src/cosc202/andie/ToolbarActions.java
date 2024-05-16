package cosc202.andie;

import java.awt.event.ActionEvent;

import java.util.*;
import javax.swing.*;
import java.awt.*;

public class ToolbarActions {

    // public createToolbarButton(){

    //     JButton toolbarButton = new JButton("Toolbar");

    // }

    public JToolBar createJToolBar(){

        JToolBar toolbar = new JToolBar("Useful Tools", 1);
        ArrayList<JButton> buttons = new ArrayList<>();

        JButton quickRotateLeft = new JButton("Left");
        JButton quickRotateRight = new JButton("Right");
        JButton quickFlip = new JButton("Flip");
        JButton quickSelect = new JButton("Select");


        for(JButton button: buttons){

            toolbar.add(button);

        }

        return toolbar;

    }

    // public ToolbarActions() {

    //     actions = new ArrayList<Action>();


    // }



        /**
     * <p>
     * Action when click Toolbar Menu Button
     * </p>
     */
    // public class ToolbarAction extends ImageAction{
    //     /**
    //      * <p>
    //      * 
    //      * </p>
    //      * 
    //      * @param name The name of the action (ignored if null).
    //      * @param icon An icon to use to represent the action (ignored if null).
    //      * @param desc A brief description of the action  (ignored if null).
    //      * @param mnemonic A mnemonic key to use as a shortcut  (ignored if null).
    //      */
    //     ToolbarAction(String name, ImageIcon icon, String desc, Integer mnemonic){

    //         super(name, icon, desc, mnemonic);
    //         putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, 3));

    //     }
        
        /**
         * <p>
         * 
         * </p>
         */
        // public void actionPerformed(ActionEvent e){

        //     JMenuBar toolbarMenuBar = new JMenuBar();
        //     Andie.createAndShowGUI.frame.add(toolbaMenuBar);

        // }

}
    
