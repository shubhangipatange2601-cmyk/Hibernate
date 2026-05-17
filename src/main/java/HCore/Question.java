package HCore;

import javax.persistence.*;
import java.util.List;

@Entity
public class Question {

    @Id
    private int questionId;
    private String question;

//  @OneToOne(cascade = CascadeType.ALL)
// @JoinColumn(name = "answer_id")   //foreign key column


@OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
private List<Answer> answers;


public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public Question(int questionId, String question, List<Answer> answers, Answer answer) {
        this.questionId = questionId;
        this.question = question;
        this.answers = answers;
    }

    public Question() {
        super();
        //TODO Auto-generated constructor stub

    }
}
