package cosc202.andie;

import java.awt.event.ActionEvent;

import java.util.*;
import javax.swing.*;

import cosc202.andie.ColourActions.ColorChannelCycleAction;

import java.awt.*;

public class ToolbarActions {
    /* Get the resource bundle from the Andie class */
    private ResourceBundle lan = Andie.lan;
    
    // public createToolbarButton(){

    // JButton toolbarButton = new JButton("Toolbar");

    // }
    public ArrayList<Action> actions;// = new ArrayList<Actions>();

    public JToolBar createJToolBar(){

        JToolBar toolbar = new JToolBar("Useful Tools", 0);
        ArrayList<JButton> buttons = new ArrayList<>();
        TransformationActions t = new TransformationActions();
        JButton quickRotateLeft = new JButton(t.new FlipAction(lan.getString("flip"), null, lan.getString("flip_desc"), null));
        buttons.add(quickRotateLeft);
        //JButton quickRotateRight = new JButton("Right");
        //JButton quickFlip = new JButton("Flip");
        //JButton quickSelect = new JButton("Select");



        for(Action a:actions){

            toolbar.add(a);

        }
        for(JButton b:buttons){

            toolbar.add(b);

        }

        return toolbar;

    }

    public ToolbarActions() {

        actions = new ArrayList<Action>();

    }

    /**
     * <p>
     * Action when click Toolbar Menu Button
     * </p>
     */
    // public class ToolbarAction extends ImageAction{
    // /**
    // * <p>
    // *
    // * </p>
    // *
    // * @param name The name of the action (ignored if null).
    // * @param icon An icon to use to represent the action (ignored if null).
    // * @param desc A brief description of the action (ignored if null).
    // * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
    // */
    // ToolbarAction(String name, ImageIcon icon, String desc, Integer mnemonic){

    // super(name, icon, desc, mnemonic);
    // putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, 3));

    // }

    /**
     * <p>
     * 
     * </p>
     */
    // public void actionPerformed(ActionEvent e){

    // JMenuBar toolbarMenuBar = new JMenuBar();
    // Andie.createAndShowGUI.frame.add(toolbaMenuBar);

    // }

}
