package networking;

import java.util.Map;

public record Message(String action, Map<String, Object> dataMap) {}
