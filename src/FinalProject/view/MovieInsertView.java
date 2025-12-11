package FinalProject.view;

import FinalProject.domain.MovieVO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MovieInsertView extends JPanel {
    JTable table;
    DefaultTableModel model;
    ArrayList<MovieVO> movieList;

    String[] header = {"번호", "영화제목", "감독", "주연배우", "장르"};
    String[] genres = {"액션", "로맨스", "SF", "공포", "코미디", "드라마", "애니메이션"};

    JPanel panS;
    JTextField[] tf = new JTextField[4];
    JComboBox<String> genreCombo;
    JButton btnAdd; // 삭제 버튼 제거

    public MovieInsertView(){
        setLayout(new BorderLayout());

        genreCombo = new JComboBox<>(genres);
        btnAdd = new JButton("영화 등록");

        panS = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5)); // 간격 5px
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // 여백

        String[] labels = {"영화번호", "제목", "감독", "주연배우", "장르"};

        for(int i=0; i<labels.length; i++) {

            JLabel lbl = new JLabel(labels[i], SwingConstants.CENTER); // 라벨 가운데 정렬
            lbl.setOpaque(true);
            lbl.setBackground(Color.LIGHT_GRAY); // 구분을 위해 배경색 살짝
            formPanel.add(lbl);


            if(i < 4) {
                tf[i] = new JTextField();
                formPanel.add(tf[i]);
            } else {
                formPanel.add(genreCombo);
            }
        }


        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnAdd.setPreferredSize(new Dimension(150, 40)); // 버튼 크기 조정
        btnPanel.add(btnAdd);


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

    public void pubSearchResult(){
        model.setRowCount(0);
        if(movieList == null) return;
        for (MovieVO vo : movieList) {
            Object[] row = {
                    vo.getMovieId(), vo.getTitle(), vo.getDirector(),
                    vo.getActor(), vo.getGenre()
            };
            model.addRow(row);
        }
    }

    public MovieVO neededInsertData() {
        MovieVO vo = new MovieVO();
        vo.setMovieId(Integer.parseInt(tf[0].getText()));
        vo.setTitle(tf[1].getText());
        vo.setDirector(tf[2].getText());
        vo.setActor(tf[3].getText());
        vo.setGenre((String)genreCombo.getSelectedItem());
        return vo;
    }

    public void setMovieList(ArrayList<MovieVO> list) { this.movieList = list; }
    public JButton getBtnAdd() { return btnAdd; }
    public JTable getTable() { return table; }
    public void initInsertData() { for(JTextField t : tf) t.setText(""); }
}