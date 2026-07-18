package com.anusri.aicodereview.service;


import org.springframework.stereotype.Service;


@Service
public class CodeAnalysisService {


    public String analyse(String code){


        StringBuilder feedback = new StringBuilder();


        int issues = 0;


        if(code.contains("System.out.println")){

            feedback.append(
                    "Avoid System.out.println. Use a logging framework. "
            );

            issues++;

        }


        if(code.contains("catch(Exception")){

            feedback.append(
                    "Avoid generic Exception handling. Catch specific exceptions. "
            );

            issues++;

        }


        if(code.length() > 500){

            feedback.append(
                    "Large code block detected. Consider splitting into methods. "
            );

            issues++;

        }


        if(issues == 0){

            feedback.append(
                    "No major issues detected. Code quality looks good."
            );

        }


        return feedback.toString();

    }



    public int calculateScore(String code){


        int score = 100;


        if(code.contains("System.out.println")){
            score -= 10;
        }


        if(code.contains("catch(Exception")){
            score -= 15;
        }


        if(code.length() > 500){
            score -= 10;
        }


        return Math.max(score,0);

    }

}