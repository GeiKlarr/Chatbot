package ph.com.halcyonmarine.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.util.Map;

@Service
public class HttpUtil {

    @Autowired
    protected HttpServletRequest httpServletRequest;


    @Autowired
    private ObjectMapper objectMapper;

    public ResponseEntity<JsonNode> httpGetRequest(String url) throws Exception{
        return httpRequest(url, HttpMethod.GET, null, null);
    }

    public ResponseEntity<JsonNode> httpPostRequest(String url, Object params) throws Exception{
        return httpRequest(url, HttpMethod.POST, params, null);
    }


    public ResponseEntity<JsonNode> httpGetReq(String url, Object map) throws Exception{
        if(map != null) {
            @SuppressWarnings("unchecked")
            Map<String, String> params = objectMapper.convertValue(map, Map.class);
            url = url+"?"+ urlEncodeUTF8(params);
        }
        return httpRequest(url, HttpMethod.GET, map, null);
    }

    public ResponseEntity<JsonNode> httpPostReq(String url, Object map) throws Exception{
        return httpRequest(url, HttpMethod.POST, map, null);
    }

    public ResponseEntity<JsonNode> httpPutReq(String url, Object map) throws Exception{
        return httpRequest(url, HttpMethod.PUT, map, null);
    }

    public ResponseEntity<JsonNode> httpDelReq(String url, Object map) throws Exception{
        return httpRequest(url, HttpMethod.DELETE, map, null);
    }

    public ResponseEntity<JsonNode> httpPatchReq(String url, Object map) throws Exception{
        return httpRequest(url, HttpMethod.PATCH, map, null);
    }


    public ResponseEntity<JsonNode> httpRequest(
            String url,
            HttpMethod method,
            Object params,
            String accessToken
    ) throws Exception {

        RestTemplate restTemplate = new RestTemplate(); // or inject a bean if you want a custom RestTemplate
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // add Authorization if accessToken is passed
        if (accessToken != null && !accessToken.isBlank()) {
            headers.set("Authorization", "Bearer " + accessToken);
        }

        HttpEntity<?> requestEntity = (params != null)
                ? new HttpEntity<>(params, headers)
                : new HttpEntity<>(headers);

        ResponseEntity<JsonNode> response = restTemplate.exchange(
                url,
                method,
                requestEntity,
                JsonNode.class
        );

        return response;
    }


    public File multipartToFile(MultipartFile multipart, String fileName) throws IllegalStateException, IOException {
        File convFile = new File(System.getProperty("java.io.tmpdir")+"/"+fileName);
        multipart.transferTo(convFile);
        return convFile;
    }

    private String urlEncodeUTF8(Map<?,?> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<?,?> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(String.format("%s=%s",
                    urlEncodeUTF8(entry.getKey().toString()),
                    urlEncodeUTF8(entry.getValue().toString())
            ));
        }
        return sb.toString();
    }

    private String urlEncodeUTF8(String s) {
        try {
            return URLEncoder.encode(s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
