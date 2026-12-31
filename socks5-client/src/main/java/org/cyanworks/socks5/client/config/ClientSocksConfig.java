package org.cyanworks.socks5.client.config;

import org.cyanworks.socks5.base.config.AbstractSocksConfig;

/// Configuration class for `socks5-client`. Use static `builder()` for instances.
///
/// @see #builder()
/// @since 1.0
public final class ClientSocksConfig extends AbstractSocksConfig {
    private ClientSocksConfig() {
    }

    /// Initialize a configuration builder.
    ///
    /// @return Configuration builder.
    /// @see ClientSocksConfigBuilder
    /// @since 1.0
    public static ClientSocksConfigBuilder builder() {
        return new ClientSocksConfigBuilder();
    }

    /// Configuration builder for `socks5-client`. Use static `builder()` for instances.
    ///
    /// @see #builder()
    /// @since 1.0
    public static final class ClientSocksConfigBuilder extends AbstractSocksConfigBuilder {
        private ClientSocksConfigBuilder() {
        }

        @Override
        public ClientSocksConfig build() {
            return new ClientSocksConfig();
        }
    }
}
