package java.sql;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class SQLException extends java.lang.Exception implements Iterable<Throwable> {

    public SQLException(String reason, String SQLState, int vendorCode) {
        super(reason);
        this.SQLState = SQLState;
        this.vendorCode = vendorCode;
    }

    public SQLException(String reason, String SQLState) {
        super(reason);
        this.SQLState = SQLState;
        this.vendorCode = 0;
    }

    public SQLException(String reason) {
        super(reason);
        this.SQLState = null;
        this.vendorCode = 0;
    }

    public SQLException() {
        super();
        this.SQLState = null;
        this.vendorCode = 0;
    }

    public SQLException(Throwable cause) {
        super(cause);
    }

    public SQLException(String reason, Throwable cause) {
        super(reason, cause);
    }

    public SQLException(String reason, String sqlState, Throwable cause) {
        super(reason, cause);
        this.SQLState = sqlState;
        this.vendorCode = 0;
    }

    public SQLException(String reason, String sqlState, int vendorCode, Throwable cause) {
        super(reason, cause);
        this.SQLState = sqlState;
        this.vendorCode = vendorCode;
    }

    /**
     * Retrieves the SQLState for this <code>SQLException</code> object.
     * 
     * @return the SQLState value
     */
    public String getSQLState() {
        return (SQLState);
    }

    /**
     * Retrieves the vendor-specific exception code for this
     * <code>SQLException</code> object.
     * 
     * @return the vendor's error code
     */
    public int getErrorCode() {
        return (vendorCode);
    }

    /**
     * Retrieves the exception chained to this <code>SQLException</code> object
     * by setNextException(SQLException ex).
     * 
     * @return the next <code>SQLException</code> object in the chain;
     *         <code>null</code> if there are none
     * @see #setNextException
     */
    public SQLException getNextException() {
        return (next);
    }

    /**
     * Adds an <code>SQLException</code> object to the end of the chain.
     * 
     * @param ex
     *            the new exception that will be added to the end of the
     *            <code>SQLException</code> chain
     * @see #getNextException
     */
    public void setNextException(SQLException ex) {
        SQLException current = this;
        while (current.next != null) {
            current = current.next;
        }
        current.next = ex;
    }

    /**
     * Returns an iterator over the chained SQLExceptions. The iterator will be
     * used to iterate over each SQLException and its underlying cause (if any).
     * 
     * @return an iterator over the chained SQLExceptions and causes in the
     *         proper order
     * 
     * @since 1.6
     */
    public Iterator<Throwable> iterator() {

        return new Iterator<Throwable>() {

            SQLException firstException = SQLException.this;
            SQLException nextException = firstException.getNextException();
            Throwable cause = firstException.getCause();

            public boolean hasNext() {
                if (firstException != null || nextException != null || cause != null) return true;
                return false;
            }

            public Throwable next() {
                Throwable throwable = null;
                if (firstException != null) {
                    throwable = firstException;
                    firstException = null;
                } else if (cause != null) {
                    throwable = cause;
                    cause = cause.getCause();
                } else if (nextException != null) {
                    throwable = nextException;
                    cause = nextException.getCause();
                    nextException = nextException.getNextException();
                } else throw new NoSuchElementException();
                return throwable;
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }

        };

    }

    /**
     * @serial
     */
    private String SQLState;

    /**
     * @serial
     */
    private int vendorCode;

    /**
     * @serial
     */
    private SQLException next;

    private static final long serialVersionUID = 2135244094396331484L;
}
