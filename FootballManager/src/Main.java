import javax.smartcardio.Card;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Main {

    static JPanel playersPanel;
    static JFrame liverpool;

    public static void main(String[] args) {
        JFrame Menu = new JFrame("Menu");
        Menu.setSize(400, 400);
        Menu.setLocationRelativeTo(null);
        Menu.setLayout(null);
        Menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        playersPanel = new JPanel(null);
        playersPanel.setBounds(170, 10, 1000, 600);
        liverpool.add(playersPanel);

        JLabel welcome = new JLabel("Welcome to the Football Manager", SwingConstants.CENTER);
        welcome.setBounds(97, 50, 200, 30);
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        welcome.setBorder(border);

        JButton newGame = new JButton("New Game");
        newGame.setBounds(135, 100, 120, 30);

        newGame.addActionListener(e -> {
            JFrame chooseLeague = new JFrame("New Game");
            chooseLeague.setSize(400, 400);
            chooseLeague.setLayout(null);
            chooseLeague.setLocationRelativeTo(null);
            chooseLeague.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            String[] [] data = {
                    {"England", "Premier League", "0"},
                    {"Germany", "Bundesliga", "1"},
                    {"Spain", "La Liga", "2"},
                    {"Italy", "Seria A", "3"},
                    {"France", "Ligue 1", "4"},
                    {"Romania", "Liga 1", "5"},
                    {"Romania", "Liga 2", "6"},
                    {"Hungary", "Otp Bank Liga", "7"},
                    {"hungary", "Otp Bank Liga 2", "8"},
                    {"Brasil", "Brasil First League", "8"},
            };

            String [] columnNames = {"Nationality", "League", "Number"};

            JTable table = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(10, 10, 370, 160);

            JButton submit = new JButton("Choose League");
            submit.setBounds(120, 200, 150, 30);

            submit.addActionListener(ev -> {
                int selectedRow = table.getSelectedRow();

                if(selectedRow != -1) {

                    if (selectedRow == 0) {
                        JOptionPane.showMessageDialog(null, "You choose the Premier League");
                        JFrame premierLeagueTeams = new JFrame("Premier League Teams");
                        premierLeagueTeams.setSize(400, 400);
                        premierLeagueTeams.setLayout(null);
                        premierLeagueTeams.setLocationRelativeTo(null);
                        premierLeagueTeams.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                        String [] [] teams = {
                                {"Afc Bournemouth", "0"},
                                {"Arsenal", "1"},
                                {"Aston Villa", "2"},
                                {"Brentford", "3"},
                                {"Brighton", "4"},
                                {"Burnley", "5"},
                                {"Chelsea", "6"},
                                {"Crystal Palace", "7"},
                                {"Everton", "8"},
                                {"Fulham", "9"},
                                {"Leeds United", "10"},
                                {"Liverpool", "11"},
                                {"Manchester City", "12"},
                                {"Manchester United", "13"},
                                {"Newcastle", "14"},
                                {"Nottingham Forrest", "15"},
                                {"Sunderland", "16"},
                                {"Tottemham", "17"},
                                {"West Ham", "18"},
                                {"Wolverhampton", "19"},
                        };

                        String[] columnNames1 = {"Teams", "Number"};

                        JTable table1 = new JTable(teams, columnNames1);
                        JScrollPane scrollPane1 = new JScrollPane(table1);
                        scrollPane1.setBounds(10, 10, 370, 250);

                        JButton chooseTeam = new JButton("Choose Team");
                        chooseTeam.setBounds(100, 300, 130, 30);

                        chooseTeam.addActionListener(ev2 ->{
                            int selectedRow1 = table1.getSelectedRow();

                            if (selectedRow1 != -1) {

                                if ( selectedRow1 == 11) {
                                    JOptionPane.showMessageDialog(null, "You choose the Liverpool Fc");
                                    JFrame liverpool = new JFrame("Liverpool Career Mode");
                                    liverpool.setSize(1200, 700);
                                    liverpool.setLayout(null);
                                    liverpool.setLocationRelativeTo(null);
                                    liverpool.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                                    String[] goalkeepersLiverpool = {"Pécsi Ármin", "Giorgi Mamardasvili", "Alisson Becker"};

                                    JList<String> list = new JList<>(goalkeepersLiverpool);

                                    JScrollPane scrollPane3 = new JScrollPane(list);
                                    scrollPane3.setBounds(10, 50, 150, 200);

                                    JLabel goalkeepersLiverpoolLabel = new JLabel("Goalkeepers", SwingConstants.CENTER);
                                    goalkeepersLiverpoolLabel.setBounds(35, 10, 100, 30);
                                    Border border2 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    goalkeepersLiverpoolLabel.setBorder(border2);

                                    String[] defendersLiverpool = {"Virgil Van Dijk", "Ibrahima Konate", "Joe Gomez", "Wataru Endo"};

                                    JList<String> list1 = new JList<>(defendersLiverpool);

                                    JScrollPane scrollPane4 = new JScrollPane(list1);
                                    scrollPane4.setBounds(180, 50, 150, 200);

                                    JLabel defendersLiverpoolLabel = new JLabel("Central Defender", SwingConstants.CENTER);
                                    defendersLiverpoolLabel.setBounds(195, 10, 120, 30);
                                    Border border3 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    defendersLiverpoolLabel.setBorder(border3);

                                    String[] fullbacksLiverpool = {"Kerkez Milos", "Andrew Robertson", "Kostas Tsimikas", "Jeremy Frimpong", "Conor Bradley"};

                                    JList<String> list2 = new JList<>(fullbacksLiverpool);
                                    JScrollPane scrollPane5 = new JScrollPane(list2);
                                    scrollPane5.setBounds(350, 50, 150, 200);

                                    JLabel fullbacksLiverpoolLabel = new JLabel("Full Backs", SwingConstants.CENTER);
                                    fullbacksLiverpoolLabel.setBounds(370, 10, 100, 30);
                                    Border border4 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    fullbacksLiverpoolLabel.setBorder(border4);

                                    String[] midfieldersLiverpool = {"Ryan Gravenberch", "Szoboszlai Dominik", "Curtis Jones", "Alexis Mac Allister", "Curtis Jones", "Florian Wirtz", "Trey Nyoni"};

                                    JList<String> list3 = new JList<>(midfieldersLiverpool);
                                    JScrollPane scrollPane6 = new JScrollPane(list3);
                                    scrollPane6.setBounds(520, 50, 150, 200);

                                    JLabel midfieldersLiverpoolLabel = new JLabel("Midfielders", SwingConstants.CENTER);
                                    midfieldersLiverpoolLabel.setBounds(540, 10, 100, 30);
                                    Border border5 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    midfieldersLiverpoolLabel.setBorder(border5);

                                    String[] wingersLiverpool = {"Mohamed Salah", "Harvey Elliott", "Ben Doak", "Cody Gakpo", "Rio Ngumoha",  "Federico Chiesa",};

                                    JList<String> list4 = new JList<>(wingersLiverpool);
                                    JScrollPane scrollPane7 = new JScrollPane(list4);
                                    scrollPane7.setBounds(690, 50, 150, 200);

                                    JLabel wingersLiverpoolLabel = new JLabel("Wingers", SwingConstants.CENTER);
                                    wingersLiverpoolLabel.setBounds(710, 10, 100, 30);
                                    Border border6 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    wingersLiverpoolLabel.setBorder(border6);

                                    String[] attackersLiverpool = {"Hugo Ekitike", "Darwin Nunez", "Jayden Danns"};

                                    JList<String> list5 = new JList<>(attackersLiverpool);
                                    JScrollPane scrollPane8 = new JScrollPane(list5);
                                    scrollPane8.setBounds(860, 50, 150, 200);

                                    JLabel attackersLiverpoolLabel = new JLabel("Attackers", SwingConstants.CENTER);
                                    attackersLiverpoolLabel.setBounds(880, 10, 100, 30);
                                    Border border7 = BorderFactory.createLineBorder(Color.BLACK, 2);
                                    attackersLiverpoolLabel.setBorder(border7);

                                    JButton selectPlayer = new JButton("Select Player");
                                    selectPlayer.setBounds(420, 270, 150, 30);

                                    selectPlayer.addActionListener(ev4 -> {
                                        String selected = null;

                                        if (list.getSelectedValue() != null) selected = list.getSelectedValue();
                                        if (list1.getSelectedValue() != null) selected = list1.getSelectedValue();
                                        if (list2.getSelectedValue() != null) selected = list2.getSelectedValue();
                                        if (list3.getSelectedValue() != null) selected = list3.getSelectedValue();
                                        if (list4.getSelectedValue() != null) selected = list4.getSelectedValue();
                                        if (list5.getSelectedValue() != null) selected = list5.getSelectedValue();

                                        if (selected != null) {
                                            if(selected.equals("Florian Wirtz")) {

                                                for (Component c : playersPanel.getComponents()) {
                                                    if ("playerProfile".equals((c.getName()))) {
                                                    playersPanel.remove(c);
                                                    }
                                                }
                                                JOptionPane.showMessageDialog(null, "You select Florian Wirtz");

                                                JPanel cardPanel1 = new JPanel(null);
                                                cardPanel1.setBounds(10, 400, 1500, 600);
                                                cardPanel1.setName("playerProfile");

                                                JLabel bornIn = new JLabel("Born In: 2003.05.03");
                                                bornIn.setFont(new Font("Arial", Font.BOLD, 16));
                                                bornIn.setBounds(170, 50, 150, 30);

                                                JLabel age = new JLabel("Age: 22");
                                                age.setFont(new Font("Arial", Font.BOLD, 16));
                                                age.setBounds(170, 70, 150, 30);

                                                JLabel nationality = new JLabel("Nationality: Germany");
                                                nationality.setFont(new Font("Arial", Font.BOLD, 16));
                                                nationality.setBounds(170, 90, 200, 30);

                                                JLabel stats = new JLabel("Florian Wirtz");
                                                stats.setFont(new Font("Arial", Font.BOLD, 26));
                                                stats.setBounds(170, 1, 320, 40);

                                                JLabel matches = new JLabel("Matches: "/* + matchesPlayed */); //Ide kell majd a lejatszott meccek szama;
                                                matches.setFont(new Font("Arial", Font.BOLD, 16));
                                                matches.setBounds(170, 130, 130, 30);

                                                JLabel goals = new JLabel("Goals: "/* + goalsScored */); // ide kell majd a rugott golok szama;
                                                goals.setFont(new Font("Arial", Font.BOLD, 16));
                                                goals.setBounds(170, 150, 130, 30);

                                                JLabel assists = new JLabel("Assists: "/* + assistsMade */); // ide majd jonnek az assistok;
                                                assists.setFont(new Font("Arial", Font.BOLD, 16));
                                                assists.setBounds(170, 170, 130, 30);

                                                String[] [] mentalAttributesWirtz = {
                                                        {"Decision" , "16"},
                                                        {"Positioning", "17"},
                                                        {"Bravery", "15"},
                                                        {"Concentration", "13"},
                                                        {"Teamwork", "16"},
                                                        {"Off The Ball", "15"},
                                                        {"Work Rate", "14"},
                                                        {"Anticipation", "18"},
                                                };

                                                String[] columnNames2 = {"Attributes", "Rating"};

                                                JTable table3 = new JTable(mentalAttributesWirtz, columnNames2);
                                                JScrollPane scrollPaneWirtz = new JScrollPane(table3);
                                                scrollPaneWirtz.setBounds(400, 60, 160, 151);

                                                String[] [] physicalAttributes = {
                                                        {"Pace", "13"},
                                                        {"Acceleration", "14"},
                                                        {"Stamina", "12"},
                                                        {"Strength", "8"},
                                                        {"Agility", "11"},
                                                };

                                                String[] columNames3 = {"Attributes", "Rating"};

                                                JTable table4 = new JTable(physicalAttributes, columNames3);
                                                JScrollPane scrollPaneWirtz1 = new JScrollPane(table4);
                                                scrollPaneWirtz1.setBounds(600, 60, 160, 151);

                                                String[] [] technicalAttributes = {
                                                        {"Passing", "17"},
                                                        {"Dribbling", "15"},
                                                        {"Finishing", "13"},
                                                        {"First Touch", "14"},
                                                        {"Crossing", "13"},
                                                        {"Tackling", "6"},
                                                        {"Technique", "13"},
                                                };

                                                String[] columnNames4 = {"Attributes", "Rating"};

                                                JTable table5 = new JTable(technicalAttributes, columnNames4);
                                                JScrollPane scrollPaneWirtz2 = new JScrollPane(table5);
                                                scrollPaneWirtz2.setBounds(800, 60, 160, 151);

                                                JLabel mentalAttributes = new JLabel("Mental", SwingConstants.CENTER);
                                                mentalAttributes.setBounds(420, 25, 120, 30);
                                                Border borderMental = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                mentalAttributes.setBorder(borderMental);

                                                JLabel physicalAttributesWirtz = new JLabel("Physical", SwingConstants.CENTER);
                                                physicalAttributesWirtz.setBounds(620, 25, 120, 30);
                                                Border borderPhysical = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                physicalAttributesWirtz.setBorder(borderPhysical);

                                                JLabel technincalAttributes = new JLabel("Techical", SwingConstants.CENTER);
                                                technincalAttributes.setBounds(820, 25, 120, 30);
                                                Border borderTechnical = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                technincalAttributes.setBorder(borderTechnical);

                                                cardPanel1.add(stats);
                                                cardPanel1.add(bornIn);
                                                cardPanel1.add(age);
                                                cardPanel1.add(nationality);
                                                cardPanel1.add(matches);
                                                cardPanel1.add(goals);
                                                cardPanel1.add(assists);
                                                cardPanel1.add(scrollPaneWirtz);
                                                cardPanel1.add(scrollPaneWirtz1);
                                                cardPanel1.add(scrollPaneWirtz2);
                                                cardPanel1.add(mentalAttributes);
                                                cardPanel1.add(physicalAttributesWirtz);
                                                cardPanel1.add(technincalAttributes);

                                                playersPanel.add(cardPanel1);
                                                playersPanel.repaint();
                                                playersPanel.revalidate();

                                            } else if (selected.equals("Mohamed Salah")){

                                                for (Component c : liverpool.getContentPane().getComponents()) {
                                                    if(c.getName() != null && c.getName().equals("playerProfile")) {
                                                        liverpool.remove(c);
                                                    }
                                                }

                                                JOptionPane.showMessageDialog(null, "You select Mohamed Salah");

                                                JPanel cardPanel2 = new JPanel(null);
                                                cardPanel2.setBounds(10, 400, 1500, 600);
                                                cardPanel2.setName("playerProfile");

                                                JLabel bornInSalah = new JLabel("Born In: 1992.06.15");
                                                bornInSalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                bornInSalah.setBounds(170, 50, 150, 30);

                                                JLabel ageSalah = new JLabel("Age: 33");
                                                ageSalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                ageSalah.setBounds(170, 70, 150, 30);

                                                JLabel nationalitySalah = new JLabel("Nationality: Egypt");
                                                nationalitySalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                nationalitySalah.setBounds(170, 90, 200, 30);

                                                JLabel statsSalah = new JLabel("Mohamed Salah");
                                                statsSalah.setFont(new Font("Arial", Font.BOLD, 26));
                                                statsSalah.setBounds(170, 1, 320, 40);

                                                JLabel matchesSalah = new JLabel("Matches: "/* + matchesPlayed */); //Ide kell majd a lejatszott meccek szama;
                                                matchesSalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                matchesSalah.setBounds(170, 130, 130, 30);

                                                JLabel goalsSalah = new JLabel("Goals: "/* + goalsScored */); // ide kell majd a rugott golok szama;
                                                goalsSalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                goalsSalah.setBounds(170, 150, 130, 30);

                                                JLabel assistsSalah = new JLabel("Assists: "/* + assistsMade */); // ide majd jonnek az assistok;
                                                assistsSalah.setFont(new Font("Arial", Font.BOLD, 16));
                                                assistsSalah.setBounds(170, 170, 130, 30);

                                                String[] [] mentalAttributesSalah = {
                                                        {"Decision" , "16"},
                                                        {"Positioning", "17"},
                                                        {"Bravery", "15"},
                                                        {"Concentration", "13"},
                                                        {"Teamwork", "16"},
                                                        {"Off The Ball", "15"},
                                                        {"Work Rate", "14"},
                                                        {"Anticipation", "18"},
                                                };

                                                String[] columnNames2_1 = {"Attributes", "Rating"};

                                                JTable table3 = new JTable(mentalAttributesSalah, columnNames2_1);
                                                JScrollPane scrollPaneSalah = new JScrollPane(table3);
                                                scrollPaneSalah.setBounds(400, 60, 160, 151);

                                                String[] [] physicalAttributesSalah = {
                                                        {"Pace", "13"},
                                                        {"Acceleration", "14"},
                                                        {"Stamina", "12"},
                                                        {"Strength", "8"},
                                                        {"Agility", "11"},
                                                };

                                                String[] columNames3_2 = {"Attributes", "Rating"};

                                                JTable table4 = new JTable(physicalAttributesSalah, columNames3_2);
                                                JScrollPane scrollPaneSalah1 = new JScrollPane(table4);
                                                scrollPaneSalah1.setBounds(600, 60, 160, 151);

                                                String[] [] technicalAttributesSalah = {
                                                        {"Passing", "17"},
                                                        {"Dribbling", "15"},
                                                        {"Finishing", "13"},
                                                        {"First Touch", "14"},
                                                        {"Crossing", "13"},
                                                        {"Tackling", "6"},
                                                        {"Technique", "13"},
                                                };

                                                String[] columnNames4_1 = {"Attributes", "Rating"};

                                                JTable table5 = new JTable(technicalAttributesSalah, columnNames4_1);
                                                JScrollPane scrollPaneSalah2 = new JScrollPane(table5);
                                                scrollPaneSalah2.setBounds(800, 60, 160, 151);

                                                JLabel mentalAttributesSalah1 = new JLabel("Mental", SwingConstants.CENTER);
                                                mentalAttributesSalah1.setBounds(420, 25, 120, 30);
                                                Border borderMentalSalah = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                mentalAttributesSalah1.setBorder(borderMentalSalah);

                                                JLabel physicalAttributesSalah1 = new JLabel("Physical", SwingConstants.CENTER);
                                                physicalAttributesSalah1.setBounds(620, 25, 120, 30);
                                                Border borderPhysicalSalah = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                physicalAttributesSalah1.setBorder(borderPhysicalSalah);

                                                JLabel technincalAttributesSalah = new JLabel("Techical", SwingConstants.CENTER);
                                                technincalAttributesSalah.setBounds(820, 25, 120, 30);
                                                Border borderTechnicalSalah = BorderFactory.createLineBorder(Color.BLACK, 2);
                                                technincalAttributesSalah.setBorder(borderTechnicalSalah);

                                                cardPanel2.add(statsSalah);
                                                cardPanel2.add(bornInSalah);
                                                cardPanel2.add(ageSalah);
                                                cardPanel2.add(nationalitySalah);
                                                cardPanel2.add(matchesSalah);
                                                cardPanel2.add(goalsSalah);
                                                cardPanel2.add(assistsSalah);
                                                cardPanel2.add(scrollPaneSalah);
                                                cardPanel2.add(scrollPaneSalah1);
                                                cardPanel2.add(scrollPaneSalah2);
                                                cardPanel2.add(mentalAttributesSalah1);
                                                cardPanel2.add(physicalAttributesSalah1);
                                                cardPanel2.add(technincalAttributesSalah);

                                                playersPanel.add(cardPanel2);
                                                playersPanel.repaint();
                                                playersPanel.revalidate();

                                            } else {
                                                JOptionPane.showMessageDialog(null, "You selected " + selected);

                                            }
                                        } else {
                                            JOptionPane.showMessageDialog(null, "Please select a player");
                                        }
                                    });

                                    JPanel panel1 = new JPanel();
                                    panel1.setBounds(10, 10, 150, 300);
                                    panel1.setLayout(new GridLayout(5, 1, 5, 5));

                                    JButton home = new JButton("Home");
                                    JButton players = new JButton("Players");
                                    JButton transfers = new JButton("Transfer Market");
                                    JButton starredPlayers = new JButton("Players List");
                                    JButton table2 = new JButton("Table");

                                    panel1.add(home);
                                    panel1.add(players);
                                    panel1.add(transfers);
                                    panel1.add(starredPlayers);
                                    panel1.add(table2);

                                    JPanel cardPanel = new JPanel(new CardLayout());
                                    cardPanel.setBounds(170, 10,1100, 400);

                                    JPanel homePanel = new JPanel();
                                    homePanel.add(new JLabel("Home"));

                                    JPanel playersPanel = new JPanel(null);
                                    playersPanel.add(goalkeepersLiverpoolLabel);
                                    playersPanel.add(scrollPane3);
                                    playersPanel.add(defendersLiverpoolLabel);
                                    playersPanel.add(scrollPane4);
                                    playersPanel.add(fullbacksLiverpoolLabel);
                                    playersPanel.add(scrollPane5);
                                    playersPanel.add(midfieldersLiverpoolLabel);
                                    playersPanel.add(scrollPane6);
                                    playersPanel.add(wingersLiverpoolLabel);
                                    playersPanel.add(scrollPane7);
                                    playersPanel.add(attackersLiverpoolLabel);
                                    playersPanel.add(scrollPane8);
                                    playersPanel.add(selectPlayer);

                                    JPanel transferPanel = new JPanel();
                                    transferPanel.add(new JLabel("Transfer Market"));

                                    JPanel listPanel = new JPanel();
                                    listPanel.add(new JLabel("Players List"));

                                    JPanel tablePanel = new JPanel();
                                    tablePanel.add(new JLabel("Premier League Table"));

                                    cardPanel.add(playersPanel, "players");
                                    cardPanel.add(transferPanel, "transfers");
                                    cardPanel.add(homePanel, "home");
                                    cardPanel.add(listPanel, "list");
                                    cardPanel.add(tablePanel, "table");

                                    CardLayout cl = (CardLayout) cardPanel.getLayout();

                                    players.addActionListener(e1 -> cl.show(cardPanel, "players"));
                                    transfers.addActionListener(e2 -> cl.show(cardPanel, "transfers"));
                                    starredPlayers.addActionListener(ev3 -> cl.show(cardPanel, "list"));
                                    table2.addActionListener(ev4 -> cl.show(cardPanel, "table"));
                                    home.addActionListener(ev5 -> cl.show(cardPanel, "home"));

                                    cl.show(cardPanel, "home");

                                    liverpool.add(panel1);
                                    liverpool.add(cardPanel);

                                    liverpool.setVisible(true);
                                }


                            } else {
                                JOptionPane.showMessageDialog(premierLeagueTeams, "Please Select A Team");
                            }
                        });

                        premierLeagueTeams.add(scrollPane1);
                        premierLeagueTeams.add(chooseTeam);

                        premierLeagueTeams.setVisible(true);
                        scrollPane1.setVisible(true);
                        chooseTeam.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Choose league");
                }
            });

            chooseLeague.add(scrollPane);
            chooseLeague.add(submit);

            submit.setVisible(true);
            chooseLeague.setVisible(true);
        });

        JButton loadGame = new JButton("Load Game");
        loadGame.setBounds(135, 150, 120, 30);

        JButton deleteGame = new JButton("Delete Game");
        deleteGame.setBounds(135, 200, 120, 30);

        JButton exitGame = new JButton("Exit");
        exitGame.setBounds(135, 250, 120, 30);

        Menu.add(welcome);
        Menu.add(newGame);
        Menu.add(loadGame);
        Menu.add(deleteGame);
        Menu.add(exitGame);

        Menu.setVisible(true);
        welcome.setVisible(true);
        newGame.setVisible(true);
        loadGame.setVisible(true);
        deleteGame.setVisible(true);
        exitGame.setVisible(true);

    }
}
