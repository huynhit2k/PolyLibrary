/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package poly.library;

import poly.library.ui.PolyLibraryJFrame;

/**
 *
 * @author DELL
 */
public class PolyLibrary {

    public static void main(String[] args) {
        // Mở giao diện chính
        java.awt.EventQueue.invokeLater(() -> {
            new PolyLibraryJFrame().setVisible(true);
        });
    }
}
