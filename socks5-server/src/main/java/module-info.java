module org.cyanworks.socks5.server {
    requires org.slf4j;
    requires transitive org.cyanworks.socks5.base;

    exports org.cyanworks.socks5.server.config;
    exports org.cyanworks.socks5.server.exception;
}