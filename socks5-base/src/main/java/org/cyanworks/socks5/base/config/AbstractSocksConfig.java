package org.cyanworks.socks5.base.config;

/// Abstract class for common library configurations for `socks5-client` and `socks5-server`. Do not
/// use or implement this class directly. Use `ClientSocksConfig` or `ServerSocksConfig` instead.
///
/// @since 1.0
public abstract class AbstractSocksConfig {
    protected AbstractSocksConfig() {
    }

    /// Abstract builder class for common library configurations for `socks5-client` and
    /// `socks5-server`. Do not use or implement this class directly. Use `ClientSocksConfig` or
    /// `ServerSocksConfig` builders instead.
    ///
    /// @since 1.0
    protected static abstract class AbstractSocksConfigBuilder {
        protected AbstractSocksConfigBuilder() {
        }

        /// Build configuration instance.
        ///
        /// @return Read-only configuration instance.
        /// @since 1.0
        protected abstract AbstractSocksConfig build();
    }
}
