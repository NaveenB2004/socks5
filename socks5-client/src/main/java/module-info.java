module org.cyanworks.socks5.client {
    requires org.slf4j;
    requires transitive org.cyanworks.socks5.base;

    exports org.cyanworks.socks5.client.config;
    exports org.cyanworks.socks5.client.exception;
}