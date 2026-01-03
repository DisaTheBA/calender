package main;

import java.awt.Component;
import java.util.Calendar;
import java.util.Date;

public class PanelDate extends javax.swing.JLayeredPane {

    private int month;
    private int year;

    public PanelDate(int month, int year) {
        initComponents();
        this.month = month;
        this.year = year;
        init();
    }

    private void init() {
        mon.asTitle();
        tue.asTitle();
        wed.asTitle();
        thu.asTitle();
        fri.asTitle();
        sat.asTitle();
        sun.asTitle();
        setDate();
    }

    private void setDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DATE, 1);
        int startDay = calendar.get(Calendar.DAY_OF_WEEK) - 1; 
        calendar.add(Calendar.DATE, -startDay);
        ToDay  toDay  = getToDay ();
        for (Component com : getComponents()) {
            Block block = (Block) com;
            if (!block.isTitle()) {
                block.setText(calendar.get(Calendar.DATE) + "");
                block.setDate(calendar.getTime());
                block.currentMonth(calendar.get(Calendar.MONTH) == month - 1);
                if (toDay .isToDay (new ToDay (calendar.get(Calendar.DATE), calendar.get(Calendar.MONTH) + 1, calendar.get(Calendar.YEAR)))) {
                    block.setAsToDay ();
                }
                calendar.add(Calendar.DATE, 1); 
            }
        }
    }

    private ToDay  getToDay () {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        return new ToDay (calendar.get(Calendar.DATE), calendar.get(Calendar.MONTH) + 1, calendar.get(Calendar.YEAR));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sun = new main.Block();
        mon = new main.Block();
        tue = new main.Block();
        wed = new main.Block();
        thu = new main.Block();
        fri = new main.Block();
        sat = new main.Block();
        block8 = new main.Block();
        block9 = new main.Block();
        block10 = new main.Block();
        block11 = new main.Block();
        block12 = new main.Block();
        block13 = new main.Block();
        block14 = new main.Block();
        block15 = new main.Block();
        block16 = new main.Block();
        block17 = new main.Block();
        block18 = new main.Block();
        block19 = new main.Block();
        block20 = new main.Block();
        block21 = new main.Block();
        block22 = new main.Block();
        block23 = new main.Block();
        block24 = new main.Block();
        block25 = new main.Block();
        block26 = new main.Block();
        block27 = new main.Block();
        block28 = new main.Block();
        block29 = new main.Block();
        block30 = new main.Block();
        block31 = new main.Block();
        block32 = new main.Block();
        block33 = new main.Block();
        block34 = new main.Block();
        block35 = new main.Block();
        block36 = new main.Block();
        block37 = new main.Block();
        block38 = new main.Block();
        block39 = new main.Block();
        block40 = new main.Block();
        block41 = new main.Block();
        block42 = new main.Block();
        block43 = new main.Block();
        block44 = new main.Block();
        block45 = new main.Block();
        block46 = new main.Block();
        block47 = new main.Block();
        block48 = new main.Block();
        block49 = new main.Block();

        setLayout(new java.awt.GridLayout(7, 7));

        sun.setForeground(new java.awt.Color(222, 12, 12));
        sun.setText("Sun");
        sun.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(sun);

        mon.setText("Mon");
        mon.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(mon);

        tue.setText("Tue");
        tue.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(tue);

        wed.setText("Wed");
        wed.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(wed);

        thu.setText("Thu");
        thu.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(thu);

        fri.setText("Fri");
        fri.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(fri);

        sat.setText("Sat");
        sat.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(sat);

        block8.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block8);

        block9.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block9);

        block10.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block10);

        block11.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block11);

        block12.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block12);

        block13.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block13);

        block14.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block14);

        block15.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block15);

        block16.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block16);

        block17.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block17);

        block18.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block18);

        block19.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block19);

        block20.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block20);

        block21.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block21);

        block22.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block22);

        block23.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block23);

        block24.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block24);

        block25.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block25);

        block26.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block26);

        block27.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block27);

        block28.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block28);

        block29.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block29);

        block30.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block30);

        block31.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block31);

        block32.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block32);

        block33.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block33);

        block34.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block34);

        block35.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block35);

        block36.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block36);

        block37.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block37);

        block38.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block38);

        block39.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block39);

        block40.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block40);

        block41.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block41);

        block42.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block42);

        block43.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block43);

        block44.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block44);

        block45.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block45);

        block46.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block46);

        block47.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block47);

        block48.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block48);

        block49.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        add(block49);
    }// </editor-fold>


    private main.Block block10;
    private main.Block block11;
    private main.Block block12;
    private main.Block block13;
    private main.Block block14;
    private main.Block block15;
    private main.Block block16;
    private main.Block block17;
    private main.Block block18;
    private main.Block block19;
    private main.Block block20;
    private main.Block block21;
    private main.Block block22;
    private main.Block block23;
    private main.Block block24;
    private main.Block block25;
    private main.Block block26;
    private main.Block block27;
    private main.Block block28;
    private main.Block block29;
    private main.Block block30;
    private main.Block block31;
    private main.Block block32;
    private main.Block block33;
    private main.Block block34;
    private main.Block block35;
    private main.Block block36;
    private main.Block block37;
    private main.Block block38;
    private main.Block block39;
    private main.Block block40;
    private main.Block block41;
    private main.Block block42;
    private main.Block block43;
    private main.Block block44;
    private main.Block block45;
    private main.Block block46;
    private main.Block block47;
    private main.Block block48;
    private main.Block block49;
    private main.Block block8;
    private main.Block block9;
    private main.Block fri;
    private main.Block mon;
    private main.Block sat;
    private main.Block sun;
    private main.Block thu;
    private main.Block tue;
    private main.Block wed;
}