package org.cyanworks.socks5.base.exception;

/// Interface for common library exception handling for socks5-client and socks5-server. Do not use
/// or implement this class directly. Use `ClientSocksExceptionCode` or `ServerSocksExceptionCode`
/// instead.
///
/// Every exception is predictable, unique to module, and should be documented as a record in an
/// implementation of this interface. Implementations are expected to implement the interface on an
/// `enum`.
///
/// @see SocksExceptionCode
/// @since 1.0
public interface SocksExceptionCode {
}
