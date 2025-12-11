package FinalProject.controller;

import FinalProject.domain.MovieVO;
import FinalProject.domain.ReservationVO;
import FinalProject.repository.MovieRepository;
import FinalProject.view.*;
import center_frame.CenterFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MovieController extends JFrame {

    MovieSearchView searchPan;
    MovieInsertView insertPan;
    MovieUpdateView updatePan;
    MovieReservationView reservePan;
    ReservationListView resListPan;


    MovieRepository repository;
    ArrayList<MovieVO> movieList;
    ArrayList<ReservationVO> resList;

    JTabbedPane tab = new JTabbedPane();

    public MovieController(boolean isAdmin) {
        repository = new MovieRepository();


        searchPan = new MovieSearchView();
        updateList("");
        searchPan.setMovieList(movieList);
        searchPan.initView();


        searchPan.getBtnSearch().addActionListener(e -> {
            movieList = repository.select(searchPan.getSearchWord(), searchPan.getCombo().getSelectedIndex());
            searchPan.setMovieList(movieList);
            searchPan.pubSearchResult();
        });
        tab.add("영화 검색", searchPan);


        if (isAdmin) {

            insertPan = new MovieInsertView();
            insertPan.setMovieList(movieList);
            insertPan.initView();

            insertPan.getBtnAdd().addActionListener(e -> {
                try {
                    repository.insert(insertPan.neededInsertData());
                    updateAllViews(isAdmin);
                    insertPan.initInsertData();
                    JOptionPane.showMessageDialog(null, "영화 등록 완료!");
                } catch(Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "입력 값을 확인하세요 (번호 중복 등).");
                }
            });
            tab.add("영화 등록", insertPan);


            updatePan = new MovieUpdateView();
            updatePan.setMovieList(movieList);
            updatePan.initView();


            updatePan.getTable().addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    updatePan.setTextField(updatePan.getTable().getSelectedRow());
                }
            });


            updatePan.getBtnUpdate().addActionListener(e -> {
                try {
                    repository.update(updatePan.neededUpdateData());
                    updateAllViews(isAdmin);
                    updatePan.initUpdateData();
                    JOptionPane.showMessageDialog(null, "수정 완료!");
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(null, "수정 실패");
                }
            });

            // 삭제 버튼
            updatePan.getBtnDelete().addActionListener(e -> {
                int id = updatePan.getSelectedMovieId();
                if(id == -1) {
                    JOptionPane.showMessageDialog(null, "삭제할 영화를 선택해주세요.");
                    return;
                }
                // 삭제 확인
                if(JOptionPane.showConfirmDialog(null, "정말 삭제하시겠습니까? (관련 예매내역도 모두 삭제됩니다)", "삭제 확인", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION){
                    repository.delete(id);
                    updateAllViews(isAdmin);
                    updatePan.initUpdateData();
                    JOptionPane.showMessageDialog(null, "삭제 완료");
                }
            });
            tab.add("영화 관리", updatePan);


            resListPan = new ReservationListView();
            resList = repository.getAllReservations();
            resListPan.setResList(resList);
            resListPan.initView();
            tab.add("전체 예매 내역", resListPan);
        }


        if (!isAdmin) {
            reservePan = new MovieReservationView();
            reservePan.setMovieList(movieList);
            reservePan.initView();

            // 테이블 클릭 시 영화 정보 띄우기
            reservePan.getTable().addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    reservePan.setTextField(reservePan.getTable().getSelectedRow());
                }
            });

            // 예매 버튼
            reservePan.getBtnReserve().addActionListener(e -> {
                int movieId = reservePan.getSelectedMovieId();
                String name = reservePan.getCustomerName();

                if (movieId == -1) {
                    JOptionPane.showMessageDialog(null, "영화를 선택해주세요.");
                    return;
                }
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "예매자 이름을 입력해주세요.");
                    return;
                }

                // 좌석 선택 다이얼로그 띄우기
                showSeatDialog(movieId, name);
            });
            tab.add("영화 예매", reservePan);
        }




        tab.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { updateAllViews(isAdmin); }
        });

        add(tab);
        setTitle(isAdmin ? "영화 예매 시스템 [관리자 모드]" : "영화 예매 시스템 [이용자 모드]");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 화면 중앙 배치
        try {
            CenterFrame cf = new CenterFrame(800, 600);
            cf.centerXY();
            setBounds(cf.getX(), cf.getY(), cf.getFw(), cf.getFh());
        } catch(Exception e) {
            setBounds(100, 100, 800, 600);
        }
        setVisible(true);
    }

    // 영화 목록 DB에서 가져오기
    private void updateList(String keyword) {
        movieList = repository.select(keyword, 0);
    }

    // 모든 뷰 새로고침 (탭 이동, 데이터 변경 시 호출)
    private void updateAllViews(boolean isAdmin) {
        updateList(""); // 영화 목록 갱신

        // 검색 탭 갱신
        if(searchPan != null) {
            searchPan.setMovieList(movieList);
            searchPan.pubSearchResult();
        }

        // 관리자용 탭 갱신
        if(insertPan != null) {
            insertPan.setMovieList(movieList);
            insertPan.pubSearchResult();
        }
        if(updatePan != null) {
            updatePan.setMovieList(movieList);
            updatePan.pubSearchResult();
        }
        if(resListPan != null) {
            resList = repository.getAllReservations(); // 예매 목록 갱신
            resListPan.setResList(resList);
            resListPan.pubSearchResult();
        }

        // 이용자용 탭 갱신
        if(reservePan != null) {
            reservePan.setMovieList(movieList);
            reservePan.pubSearchResult();
        }
    }

    private void showSeatDialog(int movieId, String customerName) {
        String ageGroup = reservePan.getSelectedAgeGroup();
        int price = reservePan.getSelectedPrice();

        JDialog seatDialog = new JDialog(this, "좌석 선택 (" + ageGroup + ")", true);
        seatDialog.setSize(400, 300);
        seatDialog.setLayout(new GridLayout(4, 5, 5, 5)); // 4행 5열 좌석 배치

        // 이미 예약된 좌석 조회
        ArrayList<String> reservedSeats = repository.getReservedSeats(movieId);

        for (char row = 'A'; row <= 'D'; row++) {
            for (int col = 1; col <= 5; col++) {
                String seatNo = row + String.valueOf(col);
                JButton seatBtn = new JButton(seatNo);

                // 예약된 좌석 처리
                if (reservedSeats.contains(seatNo)) {
                    seatBtn.setEnabled(false);
                    seatBtn.setBackground(Color.RED);
                    seatBtn.setText("X");
                } else {
                    // 예약 가능한 좌석
                    seatBtn.setBackground(Color.GREEN);
                    seatBtn.addActionListener(e -> {
                        String msg = String.format("좌석: %s\n구분: %s\n가격: %d원\n\n예매하시겠습니까?", seatNo, ageGroup, price);
                        int result = JOptionPane.showConfirmDialog(seatDialog, msg, "예매 확인", JOptionPane.YES_NO_OPTION);

                        if (result == JOptionPane.YES_OPTION) {
                            // DB에 예매 정보 저장
                            boolean success = repository.insertReservation(movieId, seatNo, customerName, ageGroup, price);

                            if (success) {
                                JOptionPane.showMessageDialog(seatDialog, "예매가 완료되었습니다!");
                                seatDialog.dispose();
                                updateAllViews(false);
                            } else {
                                JOptionPane.showMessageDialog(seatDialog, "오류가 발생했습니다. (이미 예약된 좌석일 수 있습니다.)");
                            }
                        }
                    });
                }
                seatDialog.add(seatBtn);
            }
        }
        seatDialog.setLocationRelativeTo(this); // 다이얼로그 화면 중앙 배치
        seatDialog.setVisible(true);
    }
}