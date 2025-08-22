package com.NonITAsset.Repo;


import com.NonITAsset.DTO.GroupSearchDTO;
import com.NonITAsset.DTO.ResponceObject;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface GenericPaginationRepo {
	 public <T> List<T> getPaginationByLimit(Class<T> entityClass, int pageNo, int perPage);
	 public <T> List<T> getPaginationByLimitWithStatus(Class<T> entityClass, int pageNo, int perPage,String column,String value);
		public <T> List<T> getPaginationByLimitWithColumnInt(Class<T> entityClass, int pageNo, int perPage,String column,int value);

	 public <T> List<T> getListByGroupSearch(Class<T> entityClass, GroupSearchDTO groupSearchDTO);
	public <T> List<T> getListByGroupSearchAndColumnValueInt(Class<T> entityClass, GroupSearchDTO groupSearchDTO,String column,int value);

	public <T> int getCountByGroupSearch(Class<T> entityClass, GroupSearchDTO groupSearchDTO);
	public <T> int getCountByGroupSearchAndColumnValueInt(Class<T> entityClass, GroupSearchDTO groupSearchDTO,String column,int value);

	public <T> List<T> findAllByDateColumnBetween(Class<T> entityClass, String column, Date startDate, Date endDate);
	public <T> List<T> getPaginationByLimitAndBetweenDate(Class<T> entityClass, int pageNo, int perPage, String column, Date value1, Date value2);
	public <T> int getCountByLimitAndBetweenDate(Class<T> entityClass, String column, Date value1, Date value2);
	public <T> int getCountByGroupSearchBeetweenDate(Class<T> entityClass, GroupSearchDTO groupSearchDTO);
	public <T> List<T> getListByGroupSearchBeetweenDate(Class<T> entityClass, GroupSearchDTO groupSearchDTO);
	public <T> ResponceObject getCountByMultipleColumnsGroup(Class<T> entityClass, List<String> columnNames);


}
