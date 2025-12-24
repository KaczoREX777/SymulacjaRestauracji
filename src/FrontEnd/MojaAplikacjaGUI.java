package FrontEnd;

import Pomocnicze.LosujZSzansami;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class MojaAplikacjaGUI extends JFrame {
    private JTextField fieldLiczby, fieldSzanse;
    private JTextArea consoleArea;
    private DefaultListModel<LosujZSzansami> listaModel;
    private JList<LosujZSzansami> jLista;

    public MojaAplikacjaGUI() {
        super("Manager Losowania");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout(10, 10));

        // --- LEWY PANEL (Wprowadzanie) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        fieldLiczby = new JTextField();
        fieldSzanse = new JTextField();
        JButton btnZapisz = new JButton("Zapisz / Aktualizuj Konstruktor");
        JButton btnLosuj = new JButton("Losuj z wybranego");

        leftPanel.add(new JLabel("Liczby (rozdzielone przecinkiem):"));
        leftPanel.add(fieldLiczby);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(new JLabel("Szanse (suma musi być 100):"));
        leftPanel.add(fieldSzanse);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(btnZapisz);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(btnLosuj);

        // --- PRAWY PANEL (Lista obiektów) ---
        listaModel = new DefaultListModel<>();
        jLista = new JList<>(listaModel);
        JScrollPane listScroll = new JScrollPane(jLista);
        listScroll.setBorder(BorderFactory.createTitledBorder("Zapisane Konstruktory (Kliknij by edytować)"));

        // Układ góra: lewy panel + prawy panel
        JPanel topContainer = new JPanel(new GridLayout(1, 2));
        topContainer.add(leftPanel);
        topContainer.add(listScroll);

        // --- DOLNY PANEL (Konsola) ---
        consoleArea = new JTextArea(10, 50);
        consoleArea.setEditable(false);
        consoleArea.setBackground(new Color(30, 30, 30));
        consoleArea.setForeground(Color.CYAN);
        JScrollPane consoleScroll = new JScrollPane(consoleArea);

        // DODAWANIE DO OKNA
        add(topContainer, BorderLayout.CENTER);
        add(consoleScroll, BorderLayout.SOUTH);

        // --- LOGIKA PRZYCISKÓW ---

        // ZAPISYWANIE
        btnZapisz.addActionListener(e -> {
            try {
                int[] liczby = parseStringToIntArray(fieldLiczby.getText());
                int[] szanse = parseStringToIntArray(fieldSzanse.getText());

                if (liczby.length != szanse.length) {
                    log("BŁĄD: Listy muszą mieć tę samą długość!");
                    return;
                }x

                LosujZSzansami nowy = new LosujZSzansami(liczby, szanse);

                // Jeśli coś jest zaznaczone na liście - podmień, jeśli nie - dodaj nowe
                int selectedIndex = jLista.getSelectedIndex();
                if (selectedIndex != -1) {
                    listaModel.set(selectedIndex, nowy);
                    log("Zaktualizowano wybrany konstruktor.");
                } else {
                    listaModel.addElement(nowy);
                    log("Dodano nowy konstruktor do listy.");
                }
            } catch (Exception ex) {
                log("BŁĄD: Niepoprawny format danych!");
            }
        });

        // WYBIERANIE Z LISTY DO EDYCJI
        jLista.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && jLista.getSelectedValue() != null) {
                LosujZSzansami wybrane = jLista.getSelectedValue();
                fieldLiczby.setText(arrayToString(wybrane.getLiczby()));
                fieldSzanse.setText(arrayToString(wybrane.getSzanse()));
            }
        });

        // LOSOWANIE
        btnLosuj.addActionListener(e -> {
            LosujZSzansami wybrane = jLista.getSelectedValue();
            if (wybrane != null) {
                log("Wylosowano: " + wybrane.losuj());
            } else {
                log("BŁĄD: Wybierz konstruktor z listy po prawej!");
            }
        });
    }

    // Pomocnicze metody do parsowania danych
    private int[] parseStringToIntArray(String text) {
        return Arrays.stream(text.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    private String arrayToString(int[] arr) {
        return Arrays.toString(arr).replace("[", "").replace("]", "");
    }

    private void log(String msg) {
        consoleArea.append("> " + msg + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MojaAplikacjaGUI().setVisible(true));
    }
}