package FinalProject.view;

import FinalProject.domain.MovieVO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MovieReservationView extends JPanel {
    JTable table;
    DefaultTableModel model;
    ArrayList<MovieVO> movieList;
    String[] header = {"번호", "영화제목", "감독", "주연배우", "장르"};

    JPanel panS;
    JTextField tfTitle, tfName;
    JRadioButton rbtnAdult, rbtnTeen; // 성인, 청소년 버튼
    ButtonGroup bg;
    JButton btnReserve;

    public MovieReservationView(){
        setLayout(new BorderLayout());


        panS = new JPanel(new GridLayout(4, 2, 10, 10));
        panS.setBorder(BorderFactory.createTitledBorder("예매 정보 입력"));

        tfTitle = new JTextField();
        tfTitle.setEditable(false);
        tfName = new JTextField();


        rbtnAdult = new JRadioButton("성인(14000원)");
        rbtnTeen = new JRadioButton("청소년(12000원)");
        rbtnAdult.setSelected(true);


        bg = new ButtonGroup();
        bg.add(rbtnAdult);
        bg.add(rbtnTeen);

        btnReserve = new JButton("좌석 선택 및 예매");


        panS.add(new JLabel("선택한 영화:"));
        panS.add(tfTitle);


        panS.add(new JLabel("예매자 성함:"));
        panS.add(tfName);


        panS.add(new JLabel("요금 선택:"));
        JPanel radioPan = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPan.add(rbtnAdult);
        radioPan.add(rbtnTeen);
        panS.add(radioPan);


        panS.add(new JLabel(""));
        panS.add(btnReserve);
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
                    vo.getMovieId(),
                    vo.getTitle(),
                    vo.getDirector(),
                    vo.getActor(),
                    vo.getGenre()
            };
            model.addRow(row);
        }
    }

    public void setTextField(int rowIndex){
        tfTitle.setText(model.getValueAt(rowIndex, 1).toString());
    }

    public void setMovieList(ArrayList<MovieVO> movieList) { this.movieList = movieList; }
    public JButton getBtnReserve() { return btnReserve; }
    public JTable getTable() { return table; }
    public String getCustomerName() { return tfName.getText(); }

    public int getSelectedMovieId() {
        int row = table.getSelectedRow();
        if(row == -1) return -1;
        return (int)model.getValueAt(row, 0);
    }

    public int getSelectedPrice() {
        if(rbtnAdult.isSelected()) return 14000;
        else return 12000;
    }

    public String getSelectedAgeGroup() {
        if(rbtnAdult.isSelected()) return "성인";
        else return "청소년";
    }
}