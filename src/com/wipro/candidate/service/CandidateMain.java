package com.wipro.candidate.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

    /* =====================================
       ADD CANDIDATE
       ===================================== */
    public String addCandidate(CandidateBean candBean) {

        try {
            // Validation as per specification
            if (candBean == null ||
                candBean.getName() == null ||
                candBean.getName().trim().isEmpty() ||
                candBean.getName().length() < 2 ||
                candBean.getM1() < 0 || candBean.getM1() > 100 ||
                candBean.getM2() < 0 || candBean.getM2() > 100 ||
                candBean.getM3() < 0 || candBean.getM3() > 100) {

                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();

            // Generate Candidate ID
            String candidateId = dao.generateCandidateId(candBean.getName());
            candBean.setId(candidateId);

            // Compute total marks
            int total = candBean.getM1() + candBean.getM2() + candBean.getM3();

            // Compute result and grade
            if (total >= 240) {
                candBean.setRes("PASS");
                candBean.setGrade("Distinction");
            } else if (total >= 180) {
                candBean.setRes("PASS");
                candBean.setGrade("First Class");
            } else if (total >= 150) {
                candBean.setRes("PASS");
                candBean.setGrade("Second Class");
            } else if (total >= 105) {
                candBean.setRes("PASS");
                candBean.setGrade("Third Class");
            } else {
                candBean.setRes("FAIL");
                candBean.setGrade("No Grade");
            }

            // Store candidate
            String status = dao.addCandidate(candBean);

            // Return result as per spec
            if (status.equals("SUCCESS")) {
                return candidateId + ":" + candBean.getRes();
            } else {
                return "Error";
            }

        } catch (WrongDataException e) {
            return "Data incorrect";
        }
    }

    /* =====================================
       DISPLAY ALL
       ===================================== */
    public ArrayList<CandidateBean> displayAll(String criteria) {

        try {
            if (!(criteria.equals("PASS") ||
                  criteria.equals("FAIL") ||
                  criteria.equals("ALL"))) {
                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();
            return dao.getByRes(criteria);

        } catch (WrongDataException e) {
            return null;
        }
    }

    /* =====================================
       MAIN METHOD (Sample Test Code)
       ===================================== */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CandidateMain cm = new CandidateMain();
        CandidateBean cb = new CandidateBean();

        System.out.print("Enter Name: ");
        cb.setName(sc.nextLine());

        System.out.print("Enter Mark1: ");
        cb.setM1(sc.nextInt());

        System.out.print("Enter Mark2: ");
        cb.setM2(sc.nextInt());

        System.out.print("Enter Mark3: ");
        cb.setM3(sc.nextInt());

        System.out.println(cm.addCandidate(cb));

        sc.close();
    }
}
