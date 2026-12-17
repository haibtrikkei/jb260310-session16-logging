# Sử dụng base image Debian chính thức hỗ trợ jemalloc tối ưu bộ nhớ
FROM fluent/fluentd:v1.19.3-debian-2.2

USER root

RUN gem install 'elasticsearch:~> 8.15' \
                'elastic-transport:~> 8.0' \
                fluent-plugin-elasticsearch \
                --no-document \
    && mkdir -p /fluentd/buffer \
    && chown -R fluent:fluent /fluentd

USER fluent

EXPOSE 24224 24224/udp