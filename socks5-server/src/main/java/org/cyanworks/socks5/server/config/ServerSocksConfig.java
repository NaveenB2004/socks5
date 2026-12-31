package org.cyanworks.socks5.server.config;

import org.cyanworks.socks5.base.config.AbstractSocksConfig;

/// Configuration class for `socks5-server`. Use static `builder()` for instances.
///
/// @see #builder()
/// @since 1.0
public final class ServerSocksConfig extends AbstractSocksConfig {
    private ServerSocksConfig() {
    }

    /// Initialize a configuration builder.
    ///
    /// @return Configuration builder.
    /// @see ServerSocksConfigBuilder
    /// @since 1.0
    public static ServerSocksConfigBuilder builder() {
        return new ServerSocksConfigBuilder();
    }

    /// Configuration builder for `socks5-server`. Use static `builder()` for instances.
    ///
    /// @see #builder()
    /// @since 1.0
    public static final class ServerSocksConfigBuilder extends AbstractSocksConfigBuilder {
        private ServerSocksConfigBuilder() {
        }

        @Override
        public ServerSocksConfig build() {
            return new ServerSocksConfig();
        }
    }
}
