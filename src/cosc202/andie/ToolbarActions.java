package cosc202.andie;

import java.awt.event.ActionEvent;

import java.util.*;
import javax.swing.*;

import cosc202.andie.ColourActions.ColorChannelCycleAction;

import java.awt.*;

public class ToolbarActions{

    private ResourceBundle lan = Andie.lan;

    // public createToolbarButton(){

    // JButton toolbarButton = new JButton("Toolbar");

    // }
    public ArrayList<Action> actions;// = new ArrayList<Actions>();
    //ArrayList<JButton> buttons = new ArrayList<>();

protected ArrayList actions = new ArrayList<>();

        public JToolBar createJToolBar(){

            JToolBar toolbar = new JToolBar("Useful Tools");

            /**  Sets the distance between the borders of the toolbar and the buttons
              *  in order of: top margin, left margin, bottom margin, right margin    **/
            Insets toolbarInsets = new Insets(10, 20, 10, 20);
            toolbar.setMargin(toolbarInsets);
            toolbar.setOrientation(SwingConstants.HORIZONTAL);

            /** The list of actions that will contain commonly used actions from other classes 
              * to be added to the ToolBar **/
            ArrayList<Action> actions = new ArrayList<>();
    
            /** File actions that are used most often **/
            FileActions f = new FileActions();

            actions.add(f.new FileSaveAction(lan.getString("save"), null, lan.getString("save_desc"), null));
    
            /** Edit actions that are used most often **/
            EditActions e = new EditActions();

            actions.add(e.new UndoAction(lan.getString("undo"), null, lan.getString("undo"), null));
            actions.add(e.new RedoAction(lan.getString("redo"), null, lan.getString("redo"), null));
    
            /** View actions that are used most often **/
            ViewActions v = new ViewActions();

            actions.add(v.new ZoomInAction(lan.getString("zoom_in"), null, lan.getString("zoom_in"), null));
            actions.add(v.new ZoomOutAction(lan.getString("zoom_out"), null, lan.getString("zoom_out"), null));
    
            /** Colour actions that are used most often **/
            ColourActions c = new ColourActions();

            actions.add(c.new BrightnessAdjustmentAction(lan.getString("brightness_adjustment"), null, lan.getString("brightness_adjustment_desc"), null));
            actions.add(c.new ContrastAdjustmentAction(lan.getString("contrast_adjustment"), null,lan.getString("contrast_adjustment_desc"), null));
    
            /** Transformation actions that are used most often **/
            TransformationActions t = new TransformationActions();
    
            actions.add(t.new FlipAction(lan.getString("flip"), null, lan.getString("flip_desc"), null));
            actions.add(t.new RotateAction(lan.getString("rotate_90_l"), null, lan.getString("flip_desc"), null));
            actions.add(t.new RotateAction(lan.getString("rotate_90_r"), null, lan.getString("flip_desc"), null));
    
            // /** Draw actions that are used most often **/
            // DrawActions d = new DrawActions();
            // /** Draw shape selection toolbar items **/
            // actions.add(d.new DrawShapeAction(lan.getString("rectangle"), null, lan.getString("rectangle"), null, "Rectangle"));
            // actions.add(d.new DrawShapeAction(lan.getString("oval"), null, lan.getString("oval"), null, "Oval"));
            // actions.add(d.new DrawShapeAction(lan.getString(lan.getString("line"), null, lan.getString("line"), null, "Line")));
            //     /** Needs language update **/
            // actions.add(d.new DrawShapeAction("pencil", null, "pencil", null, "Pencil"));

            // /** Fill drawing selection toolbar item **/
            // actions.add(d.new DrawFillAction(lan.getString("fill"), null, lan.getString("fill"), null));

            // /** Draw colour selection toolbar items **/
            // actions.add(d.new DrawColourAction(lan.getString("rotate_90_r"), null, lan.getString("flip_desc"), null));

            /** Selection area actions that are used most often **/
            SelectionActions s = new SelectionActions();

            actions.add(s.new SelectAction(lan.getString("select"), null, lan.getString("select_desc"), null));

        /** For every action added to the Arraylist of actions for the toolbar **/
        for(Action a:actions){

            /** Add action/button to JToolBar **/
            toolbar.add(a);
            /** Add space between the buttons in the JToolBar (can either be int width, int height, or Dimension **/
            toolbar.addSeparator(new Dimension(20, 0));

        }

        return toolbar;

    }

    // public ToolbarActions() {



    // }

    // JButton quickRotateLeft = new JButton(t.new FlipAction(lan.getString("flip"), null, lan.getString("flip_desc"), null));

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
