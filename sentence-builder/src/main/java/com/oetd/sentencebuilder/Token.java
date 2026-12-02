package com.oetd.sentencebuilder;

import jakarta.persistence.*;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

// Zenna Allwein 2026-10-23
// Aniq Sunesara 10/23/26
// Give me the exact updated TokenTransition.java and Token.java code to make the application work with our schema.


// Ethan Thompson - 11/28/2026
// Add stored procedure query definitions

@SqlResultSetMapping(
        name="TokenMapping",
        entities=@EntityResult(
                entityClass = Token.class,
                fields={
                        @FieldResult(name="token_id", column="token_id"),
                        @FieldResult(name="token_text", column="token_text"),
                        @FieldResult(name="total_count", column="total_count"),
                        @FieldResult(name="start_count", column="start_count"),
                        @FieldResult(name="end_count", column="end_count"),
                        @FieldResult(name="created_at", column="created_at"),
                }
        )
)



@Entity
@NamedStoredProcedureQuery(
        name="getTokens",
        procedureName ="getTokens",
        resultClasses = Token.class
)

@NamedStoredProcedureQuery(
        name="getTokenByText",
        procedureName="getTokenByText",
        resultClasses = Token.class,
        parameters = @StoredProcedureParameter(name="t_text", type = String.class, mode = ParameterMode.IN)
)
@NamedStoredProcedureQuery(
        name="tokenSearch",
        procedureName="tokenSearch",
        parameters = @StoredProcedureParameter(name="text", type = String.class, mode = ParameterMode.IN),
        resultClasses = Token.class
)
@Table(name = "Token")
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incremented
    @Column(name = "token_id")
    private Long token_id;

    @Column(name = "token_text", nullable = false, length = 255) // text
    private String token_text;

    @Column(name = "total_count", nullable = false) // number of occurrences
    private Long total_count;

    @Column(name = "start_count", nullable = false) // number of times word starts a sentence
    private Long start_count;

    @Column(name = "end_count", nullable = false) // number of times word ends a sentence
    private Long end_count;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime created_at; // time of the first time added

    protected Token() {}

    public Token(String text, Long total, Long start, Long end) {
        this.token_text = text;
        this.total_count = total;
        this.start_count = start;
        this.end_count = end;
    }

    public Long getToken_id() { return token_id; }
    public String getToken_text() { return token_text; }
    public Long getTotal_count() { return total_count; }
    public Long getStart_count() { return start_count; }
    public Long getEnd_count() { return end_count; }
    public LocalDateTime getCreated_at() { return created_at; }

    public void setToken_id(Long value) { token_id = value; }
    public void setToken_text(String value) { token_text = value; }
    public void setTotal_count(Long value) { total_count = value; }
    public void setStart_count(Long value) { start_count = value; }
    public void setEnd_count(Long value) { end_count = value; }
    public void setCreated_at(LocalDateTime value) { created_at = value; }

    public SimpleLongProperty idProperty() { return new SimpleLongProperty(token_id); }
    public SimpleStringProperty textProperty() { return new SimpleStringProperty(token_text); }
    public SimpleLongProperty totalCountProperty() { return new SimpleLongProperty(total_count); }
    public SimpleLongProperty startCountProperty() { return new SimpleLongProperty(start_count); }
    public SimpleLongProperty endCountProperty() { return new SimpleLongProperty(end_count); }
    public SimpleObjectProperty<LocalDateTime> createdAtProperty() {
        return new SimpleObjectProperty<>(created_at);
    }
}
