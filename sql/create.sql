DELIMITER $$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `checkImportedFiles`(IN hash_val CHAR(64))
BEGIN
    SELECT file_id FROM Imported_File
    WHERE file_hash = hash_val;
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `getImportedFiles`()
BEGIN
    SELECT * FROM Imported_File
    ORDER BY imported_at DESC, file_id DESC;
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `getTokenByText`(IN t_text VARCHAR(255))
BEGIN
    SELECT * FROM Token
    WHERE token_text = t_text;
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `getTokens`()
BEGIN
    SELECT * FROM Token;
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `getTokenTransitions`()
BEGIN
    SELECT * FROM Token_Transition;
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `tokenSearch`(IN text VARCHAR(255))
BEGIN
    SELECT * FROM Token
    WHERE token_text LIKE CONCAT('%', text, '%');
END$$

CREATE DEFINER='sb-db-user'@'%' PROCEDURE `upsertTransitionEntity`(
    IN prev_ID BIGINT,
    IN next_ID BIGINT,
    IN occur_Count BIGINT,
    IN user_Count BIGINT
)
BEGIN
    INSERT INTO Token_Transition(
        previous_token_id,
        next_token_id,
        occurrence_count,
        user_selection_count
    )
    VALUES (prev_ID, next_ID, occur_Count, user_Count)
    ON DUPLICATE KEY UPDATE
        user_selection_count = user_selection_count + 1,
        occurrence_count = occurrence_count + 1;
END$$

DELIMITER ;
