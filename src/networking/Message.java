package networking;

import java.util.Map;

public record Message(String type, Map<String, Object> dataMap) {}
