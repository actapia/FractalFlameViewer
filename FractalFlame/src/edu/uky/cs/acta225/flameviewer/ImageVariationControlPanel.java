package edu.uky.cs.acta225.flameviewer;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JTextField;

import edu.uky.cs.acta225.flame.variation.RasterVariation;
import edu.uky.cs.acta225.flame.variation.ImageVariation;
import edu.uky.cs.acta225.flame.variation.NamedVariation;

public class ImageVariationControlPanel extends ParameterizedVariationControlPanel {	
	public ImageVariationControlPanel(ImageVariation vari) {
		super(vari);
		
		JPanel imageControls = new JPanel();
		imageControls.setLayout(new BoxLayout(imageControls, BoxLayout.Y_AXIS));
		
		JPanel fileChooserPanel = new JPanel();
		JTextField fileChooserField = new JTextField();
		JButton fileChooserButton = new JButton("Browse...");
		JFileChooser jfc = new JFileChooser();
		
		JButton loadButton = new JButton("Load image");
		
		fileChooserPanel.setLayout(new BoxLayout(fileChooserPanel, BoxLayout.X_AXIS));
		fileChooserField.setPreferredSize(new Dimension(250, fileChooserField.getHeight()));
		
		fileChooserPanel.add(fileChooserField);
		fileChooserPanel.add(fileChooserButton);
		
		fileChooserButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int result = jfc.showOpenDialog(ImageVariationControlPanel.this);
				if (result == JFileChooser.CANCEL_OPTION) {
					return;
				}
				fileChooserField.setText(jfc.getSelectedFile().getAbsolutePath());
			}
		});
		
//		jfc.addActionListener(new ActionListener() {
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				fileChooserField.setText(jfc.getSelectedFile().getAbsolutePath());
//			}
//		});
		
		loadButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				File f = new File(fileChooserField.getText());
				onImageLoad(f);
				sendChangeEvent(e);
			}
		});
		
		imageControls.add(fileChooserPanel);
		imageControls.add(loadButton);
		
		imageControls.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createTitledBorder("File source"),BorderFactory.createEmptyBorder(10,10,10,10)));
		this.add(imageControls);
	}
	
	public void onImageLoad(File f) {
		try {
			((ImageVariation)variation).setImage(f);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}
