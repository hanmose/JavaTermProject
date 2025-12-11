package FinalProject.view;

import FinalProject.domain.MovieVO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MovieUpdateView extends JPanel {
    JTable table;
    DefaultTableModel model;
    ArrayList<MovieVO> movieList;


    String[] header = {"번호", "영화제목", "감독", "주연배우", "장르"};
    String[] genres = {"액션", "로맨스", "SF", "공포", "코미디", "드라마", "애니메이션"};

    JPanel panS;
    JTextField[] tf = new JTextField[4];
    JComboBox<String> genreCombo;
    JButton btnUpdate, btnDelete;

    public MovieUpdateView(){
        setLayout(new BorderLayout());

        genreCombo = new JComboBox<>(genres);
        btnUpdate = new JButton("영화 수정");
        btnDelete = new JButton("영화 삭제");


        panS = new JPanel(new BorderLayout());


        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5)); // 간격 5px
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // 안쪽 여백

        String[] labels = {"영화번호", "제목", "감독", "주연배우", "장르"};

        for(int i=0; i<labels.length; i++) {

            JLabel lbl = new JLabel(labels[i], SwingConstants.CENTER);
            lbl.setOpaque(true);
            lbl.setBackground(Color.LIGHT_GRAY);
            formPanel.add(lbl);


            if(i < 4) {
                tf[i] = new JTextField();
                formPanel.add(tf[i]);
            } else {
                formPanel.add(genreCombo);
            }
        }


        tf[0].setEditable(false);


        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnUpdate.setPreferredSize(new Dimension(100, 40));
        btnDelete.setPreferredSize(new Dimension(100, 40));
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);


        panS.add(formPanel, BorderLayout.CENTER);
        panS.add(btnPanel, BorderLayout.SOUTH);
    }

    public void initView(){
        model = new DefaultTableModel(header, 0){
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);

        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panS, BorderLayout.SOUTH);
        pubSearchResult();
    }


    public void setTextField(int rowIndex){
        tf[0].setText(model.getValueAt(rowIndex, 0).toString()); // 번호
        tf[1].setText(model.getValueAt(rowIndex, 1).toString()); // 제목
        tf[2].setText(model.getValueAt(rowIndex, 2).toString()); // 감독
        tf[3].setText(model.getValueAt(rowIndex, 3).toString()); // 배우
        genreCombo.setSelectedItem(model.getValueAt(rowIndex, 4).toString()); // 장르
    }

    public void pubSearchResult(){
        model.setRowCount(0);
        if(movieList == null) return;
        for (MovieVO vo : movieList) {
            Object[] row = {
                    vo.getMovieId(),
                    vo.getTitle(),
                    vo.getDirector(),
                    vo.getActor(),
                    vo.getGenre()
            };
            model.addRow(row);
        }
    }

    public MovieVO neededUpdateData() {
        MovieVO vo = new MovieVO();
        vo.setMovieId(Integer.parseInt(tf[0].getText()));
        vo.setTitle(tf[1].getText());
        vo.setDirector(tf[2].getText());
        vo.setActor(tf[3].getText());
        vo.setGenre((String)genreCombo.getSelectedItem());
        return vo;
    }

    public void initUpdateData() {
        for(JTextField t : tf) t.setText("");
        genreCombo.setSelectedIndex(0);
    }

    public int getSelectedMovieId() {
        try { return Integer.parseInt(tf[0].getText()); }
        catch (Exception e) { return -1; }
    }

    public void setMovieList(ArrayList<MovieVO> movieList) { this.movieList = movieList; }
    public JButton getBtnUpdate() { return btnUpdate; }
    public JButton getBtnDelete() { return btnDelete; }
    public JTable getTable() { return table; }
}