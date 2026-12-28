package raleighnc.events.scraper;

/**
 * Signals that a scrape failed, so the run must not be reported as successful.
 */
public class ScrapeException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new ScrapeException.
     *
     * @param message what failed
     * @param cause   the underlying failure, or null
     */
    public ScrapeException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
