package worker.kontak;

import model.Kontak;
import service.KontakService;
import view.KontakFrame;
import javax.swing.*;

public class DeleteKontakWorker extends SwingWorker<Void, Void> {
    private final KontakFrame frame;
    private final KontakService kontakService;
    private final Kontak kontak;

    public DeleteKontakWorker(KontakFrame frame, KontakService kontakService, Kontak kontak) {
        this.frame = frame;
        this.kontakService = kontakService;
        this.kontak = kontak;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Menghapus kontak...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        kontakService.deleteKontak(kontak);
        return null;
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
        try {
            get();
            frame.getProgressBar().setString("Kontak berhasil dihapus");
            JOptionPane.showMessageDialog(frame, 
                "Kontak berhasil dihapus!", 
                "Sukses", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            frame.getProgressBar().setString("Gagal menghapus");
            JOptionPane.showMessageDialog(frame,
                    "Error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}