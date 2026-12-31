package org.cyanworks.socks5.client.exception;

import org.cyanworks.socks5.base.config.AbstractSocksConfig;
import org.cyanworks.socks5.base.exception.AbstractSocksException;

/// Exception class for `socks5-client`.
///
/// @see ClientSocksExceptionCode
/// @since 1.0
public final class ClientSocksException extends AbstractSocksException {
    /// Create SOCKS exception with given module specific exception code.
    ///
    /// @param code Module specific exception code.
    /// @see ClientSocksExceptionCode
    /// @since 1.0
    public ClientSocksException(final ClientSocksExceptionCode code) {
        super(code);
    }

    /// Create SOCKS exception with given module specific exception code and exception message.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @see ClientSocksExceptionCode
    /// @since 1.0
    public ClientSocksException(final ClientSocksExceptionCode code,
                                final String message) {
        super(code, message);
    }

    /// Create SOCKS exception with given module specific exception code and throwable cause.
    ///
    /// @param code  Module specific exception code.
    /// @param cause Throwable cause.
    /// @see ClientSocksExceptionCode
    /// @since 1.0
    public ClientSocksException(final ClientSocksExceptionCode code,
                                final Throwable cause) {
        super(code, cause);
    }

    /// Create SOCKS exception with given module specific exception code, exception message, and
    /// throwable cause.
    ///
    /// @param code    Module specific exception code.
    /// @param message Exception message detailing what gone wrong.
    /// @param cause   Throwable cause.
    /// @see ClientSocksExceptionCode
    /// @since 1.0
    public ClientSocksException(final ClientSocksExceptionCode code,
                                final String message,
                                final Throwable cause) {
        super(code, message, cause);
    }
}
