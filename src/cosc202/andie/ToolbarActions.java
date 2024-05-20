
package cosc202.andie;

import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import javax.imageio.*;

public class ToolbarActions{

  private ResourceBundle lan = Andie.lan;

/** The list of actions that will contain commonly used actions from other classes 
  * to be added to the ToolBar **/
  public ArrayList<Action> actions;
  public Action toolbarButtonAction;
    //ArrayList<JButton> buttons = new ArrayList<>();

  public JToolBar toolbar;

  public ToolbarActions(){

    actions = new ArrayList<Action>();
    /** File actions that are used most often **/
    FileActions f = new FileActions();
    
    actions.add(f.new FileSaveAction(null, createButtonIcon("Save_Icon.png"), lan.getString("save_desc"), null));

    /** Edit actions that are used most often **/
    EditActions e = new EditActions();

    actions.add(e.new UndoAction(null, createButtonIcon("Undo_Icon.png"), lan.getString("undo"), null));
    actions.add(e.new RedoAction(null, createButtonIcon("Redo_Icon.png"), lan.getString("redo"), null));

    /** View actions that are used most often **/
    ViewActions v = new ViewActions();

    actions.add(v.new ZoomInAction(null, createButtonIcon("Zoom_In_Icon.png"), lan.getString("zoom_in"), null));
    actions.add(v.new ZoomOutAction(null, createButtonIcon("Zoom_Out_Icon.png"), lan.getString("zoom_out"), null));

    /** Colour actions that are used most often **/
    ColourActions c = new ColourActions();

    actions.add(c.new BrightnessAdjustmentAction(null, createButtonIcon("Brightness_Icon.png"), lan.getString("brightness_adjustment_desc"), null));
    actions.add(c.new ContrastAdjustmentAction(null, createButtonIcon("Contrast_Icon.png"), lan.getString("contrast_adjustment_desc"), null));

    /** Transformation actions that are used most often **/
    TransformationActions t = new TransformationActions();

    actions.add(t.new FlipAction(lan.getString("flip_hori"), null, null, null));
    actions.add(t.new FlipAction(lan.getString("flip_vert"), null, null, null));
    actions.add(t.new RotateAction(lan.getString("rotate_90_l"), null, lan.getString("flip_desc"), null));
    actions.add(t.new RotateAction(lan.getString("rotate_90_r"), null, lan.getString("flip_desc"), null));

    // /** Draw actions that are used most often **/
    DrawActions d = new DrawActions();
    // /** Draw shape selection toolbar items **/
    actions.add(d.new DrawShapeAction(null, createButtonIcon("Draw_Rectangle_Icon.png"), lan.getString("rectangle"), null, "Rectangle"));
    actions.add(d.new DrawShapeAction(null, createButtonIcon("Draw_Oval_Icon.png"), lan.getString("rectangle"), null, "Oval"));
    actions.add(d.new DrawShapeAction(null, createButtonIcon("Draw_Line_Icon.png"), lan.getString("rectangle"), null, "Line"));
    actions.add(d.new DrawShapeAction(null, createButtonIcon("Pencil_Icon.png"), lan.getString("rectangle"), null, "Pencil"));

    //     /** Needs language update **/
    // actions.add(d.new DrawShapeAction("pencil", null, "pencil", null, "Pencil"));

    // /** Fill drawing selection toolbar item **/
    // actions.add(d.new DrawFillAction(lan.getString("fill"), null, lan.getString("fill"), null));

    /** Draw colour selection toolbar items **/
    actions.add(d.new DrawColourAction(null, createButtonIcon("Color_Wheel_Icon.png"), lan.getString("custom_desc"), null, null));

    /** Selection area actions that are used most often **/
    SelectionActions s = new SelectionActions();

    actions.add(s.new SelectAction(null, createButtonIcon("Select_Icon.png"), lan.getString("select_desc"), null));
    
  }

  public JMenu createToolbarButton(){
    
    toolbarButtonAction = new ToolbarButtonAction(lan.getString("show_toolbar"), null, lan.getString("toolbar_btn_desc"), Integer.valueOf(KeyEvent.VK_T));
    JMenu toolbarButton = new JMenu(lan.getString("toolbar"));
    toolbarButton.add(new JMenuItem(toolbarButtonAction));
 
    return toolbarButton;

  }

  public ImageIcon createButtonIcon(String imageName){

    ImageIcon imageIcon = null;

    try {

      Image image = ImageIO.read(Andie.class.getClassLoader().getResource(imageName));
      imageIcon = new ImageIcon(image);
      return imageIcon;

    } 
  
    catch (Exception ex) {

      /** If the image is corrupted or doesn't exist in the assets of the program **/
      ex.printStackTrace();
      return imageIcon;

    }

  }

  public JToolBar createJToolBar(){

    toolbar = new JToolBar("Useful Tools");

    /**  Sets the distance between the borders of the toolbar and the buttons
      *  in order of: top margin, left margin, bottom margin, right margin    **/
    Insets toolbarInsets = new Insets(10, 20, 10, 20);
    toolbar.setMargin(toolbarInsets);
    toolbar.setOrientation(SwingConstants.HORIZONTAL);
    //toolbar.setOrientation(SwingConstants.VERTICAL);

  /** For every action added to the Arraylist of actions for the toolbar **/
    for(Action a:actions){
      
    /** Add action/button to JToolBar **/
      toolbar.add(a);
    /** Add space between the buttons in the JToolBar (can either be int width, int height, or Dimension **/
      toolbar.addSeparator(new Dimension(20, 0));

    }

    return toolbar;

}

  public class ToolbarButtonAction extends ImageAction{
  /**
  * <p>
  * Creates an action for the toolbar button in the JMenuBar 
  * </p>
  *
  * @param name The name of the action (ignored if null).
  * @param icon An icon to use to represent the action (ignored if null).
  * @param desc A brief description of the action (ignored if null).
  * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
  */
    ToolbarButtonAction(String name, ImageIcon icon, String desc, Integer mnemonic){

      super(name, icon, desc, mnemonic);
      putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, 3));

    }

  /**
   * <p>
   * 
   * </p>
   */
    public void actionPerformed(ActionEvent e){

      /** If the toolbar is visible **/
      if(toolbar.isVisible()){

      /** On press of the toolbar button when the toolbar is visible, 
        * the toolbar will become invisible, and the text for the toolbar 
        * label will change accordingly. **/
        putValue(NAME, lan.getString("show_toolbar"));
        toolbar.setVisible(false);

      }

      else{
      /** On press of the toolbar button when the toolbar is invisible, 
        * the toolbar will become visible, and the text for the toolbar 
        * label will change accordingly. **/
        putValue(NAME, lan.getString("hide_toolbar"));
        toolbar.setVisible(true);

      }

    }

  }

}

