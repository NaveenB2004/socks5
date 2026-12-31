package org.cyanworks.socks5.server.exception;

import org.cyanworks.socks5.base.config.AbstractSocksConfig;
import org.cyanworks.socks5.base.exception.AbstractSocksException;

/// Exception class for `socks5-server`.
///
/// @see ServerSocksExceptionCode
/// @since 1.0
public final class ServerSocksException extends AbstractSocksException {
    /// Create SOCKS exception with given module specific exception code.
    ///
    /// @param code Module specific exception code.
    /// @see ServerSocksExceptionCode
    /// @since 1.0
    public ServerSocksException(final ServerSocksExceptionCode code) {
        super(code);
    }

    /// Create SOCKS exception with given module specific exception code and exception message.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @see ServerSocksExceptionCode
    /// @since 1.0
    public ServerSocksException(final ServerSocksExceptionCode code,
                                final String message) {
        super(code, message);
    }

    /// Create SOCKS exception with given module specific exception code and throwable cause.
    ///
    /// @param code  Module specific exception code.
    /// @param cause Throwable cause.
    /// @see ServerSocksExceptionCode
    /// @since 1.0
    public ServerSocksException(final ServerSocksExceptionCode code,
                                final Throwable cause) {
        super(code, cause);
    }

    /// Create SOCKS exception with given module specific exception code, exception message, and
    /// throwable cause.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @param cause   Throwable cause.
    /// @see ServerSocksExceptionCode
    /// @since 1.0
    public ServerSocksException(final ServerSocksExceptionCode code,
                                final String message,
                                final Throwable cause) {
        super(code, message, cause);
    }
}
