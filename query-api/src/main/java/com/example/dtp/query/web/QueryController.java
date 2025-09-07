package com.example.dtp.query.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class QueryController {

  @Autowired
  private ElasticsearchOperations elasticsearchOperations;

  @GetMapping("/search")
  public SearchHits<Map> search(@RequestParam String field, @RequestParam String value) {
    Criteria criteria = new Criteria(field).is(value);
    CriteriaQuery query = new CriteriaQuery(criteria);

    // ✅ Fixed version
    return elasticsearchOperations.search(
            query,
            Map.class,
            IndexCoordinates.of("transactions")
    );
  }
}
