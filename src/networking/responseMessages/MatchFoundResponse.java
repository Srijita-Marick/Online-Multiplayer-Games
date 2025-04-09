package networking.responseMessages;

import networking.server_events.ServerEventListener;

import java.io.Serializable;

public record MatchFoundResponse() implements Serializable,Response {
}
