import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Task5 {
    private static final Logger logger = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX: Expected validation failure logged as warning.
                logger.warn("Validation failed: document is null.");
                return ValidationResult.invalid("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                // FIX: Handle expected validation failure without throwing.
                logger.warn("Validation failed: document content is empty.");
                return ValidationResult.invalid("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception ex) {
            // FIX: Replace printStackTrace() with structured logging.
            logger.error("Unexpected validation error.", ex);
            // FIX: Return failure object instead of null.
            return ValidationResult.invalid("Validation failed");
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult result = validate(doc);
                // FIX: Prevent NullPointerException before calling isValid().
                if (result != null && result.isValid()) {
                    saveResult(result);
                }
            } catch (Exception ex) {
                // FIX: Log unexpected exceptions instead of swallowing them.
                logger.error("Batch validation error.", ex);
            }
        }
    }

    private ValidationResult runValidationRules(String content){ return null; }
    private void saveResult(ValidationResult result){}
}
