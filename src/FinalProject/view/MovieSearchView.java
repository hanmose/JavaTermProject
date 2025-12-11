package FinalProject.view;

import FinalProject.domain.MovieVO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MovieSearchView extends JPanel {
    JTable table;
    DefaultTableModel model;
    ArrayList<MovieVO> movieList;


    String[] header = {"번호", "영화제목", "감독", "주연배우", "장르"};

    JPanel panN;
    JComboBox<String> combo;
    JTextField textSearch;
    JButton btnSearch;
    String[] comboStr = {"영화제목", "감독", "주연배우"};

    public MovieSearchView(){
        setLayout(new BorderLayout());

        combo = new JComboBox<>(comboStr);
        textSearch = new JTextField(20);
        btnSearch = new JButton("검색");

        panN = new JPanel();
        panN.add(combo);
        panN.add(new JLabel("검색어: "));
        panN.add(textSearch);
        panN.add(btnSearch);
    }

    public void initView(){
        model = new DefaultTableModel(header, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);


        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);

        JScrollPane scrollPane = new JScrollPane(table);

        add(panN, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        pubSearchResult();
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

    public void setMovieList(ArrayList<MovieVO> movieList){ this.movieList = movieList; }
    public String getSearchWord(){ return textSearch.getText(); }
    public JButton getBtnSearch() { return btnSearch; }
    public JComboBox<String> getCombo() { return combo; }
}