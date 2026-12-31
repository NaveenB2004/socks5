package org.cyanworks.socks5.base.exception;

/// Abstract class for common library exception handling for socks5-client and socks5-server. Do not
/// use or implement this class directly. Use `ClientSocksException` or `ServerSocksException`
/// instead.
///
/// Every exception is predictable, unique to module, and should be documented as a record in an
/// implementation of `SocksExceptionCode` interface. Implementations are expected to implement the
/// interface on an `enum`.
///
/// @see SocksExceptionCode
/// @since 1.0
public abstract class AbstractSocksException extends Exception {
    protected final SocksExceptionCode code;

    /// Create SOCKS exception with given module specific exception code.
    ///
    /// @param code Module specific exception code.
    /// @see SocksExceptionCode
    /// @since 1.0
    protected AbstractSocksException(final SocksExceptionCode code) {
        super();
        this.code = code;
    }

    /// Create SOCKS exception with given module specific exception code and exception message.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @see SocksExceptionCode
    /// @since 1.0
    protected AbstractSocksException(final SocksExceptionCode code,
                                     final String message) {
        super(message);
        this.code = code;
    }

    /// Create SOCKS exception with given module specific exception code and throwable cause.
    ///
    /// @param code  Module specific exception code.
    /// @param cause Throwable cause.
    /// @see SocksExceptionCode
    /// @since 1.0
    protected AbstractSocksException(final SocksExceptionCode code,
                                     final Throwable cause) {
        super(cause);
        this.code = code;
    }

    /// Create SOCKS exception with given module specific exception code, exception message, and
    /// throwable cause.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @param cause   Throwable cause.
    /// @see SocksExceptionCode
    /// @since 1.0
    protected AbstractSocksException(final SocksExceptionCode code,
                                     final String message,
                                     final Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    /// Get module specific exception code.
    ///
    /// @return Module specific exception code.
    /// @see SocksExceptionCode
    /// @since 1.0
    public final SocksExceptionCode getExceptionCode() {
        return code;
    }
}
