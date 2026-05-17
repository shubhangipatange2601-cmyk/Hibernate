package HCore;

import javax.persistence.*;

@Entity
public class Answer {

       @Id
       private int AnswerId;
       private String answer;

       @ManyToOne
       @JoinColumn(name = "question_id")
       private Question question;

    public int getAnswerId() {
        return AnswerId;
    }

    public void setAnswerId(int answerId) {
        AnswerId = answerId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Answer(int answerId, String answer) {
        AnswerId = answerId;
        this.answer = answer;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public Answer() {
        // default constructor (required by Hibernate)
    }

}
