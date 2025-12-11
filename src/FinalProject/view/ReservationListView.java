package FinalProject.view;

import FinalProject.domain.ReservationVO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ReservationListView extends JPanel {
    JTable table;
    DefaultTableModel model;
    ArrayList<ReservationVO> resList;
    String[] header = {"예매번호", "영화제목", "좌석번호", "예매자명", "구분", "결제금액"};

    public ReservationListView() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("전체 예매 내역 현황", SwingConstants.CENTER);
        title.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(title, BorderLayout.NORTH);
    }

    public void initView() {
        model = new DefaultTableModel(header, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        add(new JScrollPane(table), BorderLayout.CENTER);
        pubSearchResult();
    }

    public void pubSearchResult() {
        model.setRowCount(0);
        if (resList == null) return;
        for (ReservationVO vo : resList) {
            Object[] row = {
                    vo.getResId(),
                    vo.getMovieTitle(),
                    vo.getSeatNo(),
                    vo.getCustomerName(),
                    vo.getAgeGroup(),      // 추가
                    vo.getPaidAmount()     // 추가
            };
            model.addRow(row);
        }
    }
    public void setResList(ArrayList<ReservationVO> resList) { this.resList = resList; }
}