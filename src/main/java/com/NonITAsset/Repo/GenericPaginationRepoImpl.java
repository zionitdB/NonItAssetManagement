package com.NonITAsset.Repo;


import com.NonITAsset.DTO.Column;
import com.NonITAsset.DTO.GroupSearchDTO;
import com.NonITAsset.DTO.ResponceObject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class GenericPaginationRepoImpl implements GenericPaginationRepo {
	@PersistenceContext
	EntityManager entityManager;

	@Transactional
	public <T> T saveEntity(T entity) {
		return entityManager.merge(entity);
	}



	public <T> ResponceObject getCountByMultipleColumnsGroup(Class<T> entityClass, List<String> columnNames) {
		ResponceObject responceObject = new ResponceObject();
		try {
			// Construct the SELECT clause for the columns dynamically
			StringBuilder selectClause = new StringBuilder();
			for (String columnName : columnNames) {
				selectClause.append("e.").append(columnName).append(", ");
			}
			// Remove trailing comma and space
			selectClause.setLength(selectClause.length() - 2);

			// Construct the GROUP BY clause for the columns dynamically
			StringBuilder groupByClause = new StringBuilder();
			for (String columnName : columnNames) {
				groupByClause.append("e.").append(columnName).append(", ");
			}
			// Remove trailing comma and space
			groupByClause.setLength(groupByClause.length() - 2);

			// Construct the complete query
			String countQuery = "SELECT " + selectClause.toString() + ", COUNT(e) FROM " + entityClass.getSimpleName() + " e GROUP BY " + groupByClause.toString();
			//System.out.println("Query "+countQuery);
			// Execute the query and get results
			List<Object[]> result = this.entityManager.createQuery(countQuery).getResultList();
			for(Object[] objects:result){

				String status=(String)objects[0];
				Long count = (Long) objects[1];
				//System.out.println("Staus "+status);
				//System.out.println("count "+count);
			}
			// Process the result
			if (result.isEmpty()) {
				responceObject.setCode(200);
				responceObject.setMessage("No records found");
			} else {
				responceObject.setCode(200);
				responceObject.setMessage("Query executed successfully");
				responceObject.setResults(result);// Assuming 'data' is a field in ResponseObject to store the result
			}

			// Return the response object
			return responceObject;
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}


	public <T> ResponceObject checkUnique(Class<T> entityClass, String columnName, String value) {
		 ResponceObject responceObject= new ResponceObject();
	        try {
	            long result = 0L;
	            
	            // Get the total count of records in the entity table
	            String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e where e."+columnName+" =: serachText";
	            result = ((Long) this.entityManager.createQuery(countQuery).setParameter("serachText", value).getSingleResult()).longValue();
	            //System.out.println("Total count: " + result);
	            if(result==0) {
	            	responceObject.setCode(200);
	            	responceObject.setMessage("Valid Input");
	            }else {
	            	responceObject.setCode(500);
	            	responceObject.setMessage("Value already Exits");
	            }
	           
	            // Return the paginated results
	            return responceObject;
	        } finally {
	            if (this.entityManager.isOpen()) {
	                this.entityManager.close();
	            }
	        }
	    }

	public <T> List<T> findAllByDateColumnBetween(Class<T> entityClass, String column, Date startDate, Date endDate) {
		try {
			// Create the paginated query with BETWEEN for dates
			TypedQuery<T> typedQuery = this.entityManager.createQuery(
					"SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e." + column + " BETWEEN :startDate AND :endDate", entityClass);

			// Set the parameters for the start and end dates
			typedQuery.setParameter("startDate", startDate);
			typedQuery.setParameter("endDate", endDate);

			return typedQuery.getResultList();
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}
	public <T> List<T> getPaginationByLimitAndBetweenDate(Class<T> entityClass, int pageNo, int perPage, String column, Date value1, Date value2) {
		try {
			long result = 0L;

			// Get the total count of records in the entity table with the filter
			String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e WHERE e." + column + " BETWEEN :value1 AND :value2";
			result = ((Long) this.entityManager.createQuery(countQuery)
					.setParameter("value1", value1)
					.setParameter("value2", value2)
					.getSingleResult()).longValue();
			//System.out.println("Total count with filter: " + result);

			// Create the paginated query with the BETWEEN filter
			TypedQuery<T> typedQuery = this.entityManager.createQuery(
					"SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e." + column + " BETWEEN :value1 AND :value2", entityClass);

			// Set the parameters for the range
			typedQuery.setParameter("value1", value1);
			typedQuery.setParameter("value2", value2);

			// Set pagination
			int firstResult = (pageNo - 1) * perPage;
			typedQuery.setFirstResult(firstResult);
			typedQuery.setMaxResults(perPage);

			// Return the paginated and filtered results
			return typedQuery.getResultList();
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}
	public <T> int getCountByLimitAndBetweenDate(Class<T> entityClass, String column, Date value1, Date value2) {
		try {
			long result = 0L;

			// Get the total count of records in the entity table with the filter
			String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e WHERE e." + column + " BETWEEN :value1 AND :value2";
			result = ((Long) this.entityManager.createQuery(countQuery)
					.setParameter("value1", value1)
					.setParameter("value2", value2)
					.getSingleResult()).longValue();
			//System.out.println("Total count with filter: " + result);

			return (int) result;
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}

	public <T> List<T> getListByGroupSearchBeetweenDate(Class<T> entityClass, GroupSearchDTO groupSearchDTO) {
		try {
			int pageNo = groupSearchDTO.getPageNo();
			int perPage = groupSearchDTO.getPerPage();
			String queryStr = "from " + entityClass.getSimpleName() + " e where ";
			int paramIndex = 0;

			// Dynamically build the query string based on provided search criteria
			boolean hasSearchCriteria = false;

			// Loop through columns for LIKE and BETWEEN conditions
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					if ("BETWEEN".equalsIgnoreCase(columnSearch.getSearchType())) {
						// Handle BETWEEN logic (assuming two values: value1 and value2)
						if (paramIndex == 0) {
							queryStr += " e." + columnSearch.getColumnName() + " BETWEEN :value1" + paramIndex + " AND :value2" + paramIndex;
						} else {
							queryStr += " AND e." + columnSearch.getColumnName() + " BETWEEN :value1" + paramIndex + " AND :value2" + paramIndex;
						}
						paramIndex++;
					} else {
						// Handle LIKE logic for other columns
						if (paramIndex == 0) {
							queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
						} else {
							queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
						}
						paramIndex++;
					}
					hasSearchCriteria = true;
				}
			}

			// If no search criteria, return empty result
			if (!hasSearchCriteria) {
				//System.out.println("No search criteria provided. Returning empty result.");
				return new ArrayList<>();
			}

			System.out.println("QUERY STRING: " + queryStr);

			// Create the typed query
			TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

			// Set parameters for the LIKE and BETWEEN searches
			paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					// Log parameter setting
					if ("BETWEEN".equalsIgnoreCase(columnSearch.getSearchType())) {
						// Set parameters for BETWEEN range
						typedQuery.setParameter("value1" + paramIndex, columnSearch.getFromDate());
						typedQuery.setParameter("value2" + paramIndex, columnSearch.getToDate());
					} else {
						// Set parameters for LIKE
						//System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");
						typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
					}
					paramIndex++;  // Increment paramIndex for each parameter
				}
			}

			// Get total count of results for pagination (this could be optimized)


			//System.out.println("Total count: " +  typedQuery.getResultList().size());
			// Pagination logic
			int firstResult = (pageNo - 1) * perPage;
			int maxResults = perPage;

			// Set pagination for the query
			typedQuery.setFirstResult(firstResult);
			typedQuery.setMaxResults(maxResults);

			// Execute the query and return the results
			return typedQuery.getResultList();
		} catch (Exception e) {
			System.err.println("Error occurred while executing the query: " + e.getMessage());
			e.printStackTrace();
			throw e;  // Rethrow the exception for further handling or logging
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}




	public <T> int getCountByGroupSearchBeetweenDate(Class<T> entityClass, GroupSearchDTO groupSearchDTO) {
		try {
			int pageNo = groupSearchDTO.getPageNo();
			int perPage = groupSearchDTO.getPerPage();
			String queryStr = "from " + entityClass.getSimpleName() + " e where ";
			int paramIndex = 0;

			// Dynamically build the query string based on provided search criteria
			boolean hasSearchCriteria = false;

			// Loop through columns for LIKE and BETWEEN conditions
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					if ("BETWEEN".equalsIgnoreCase(columnSearch.getSearchType())) {
						// Handle BETWEEN logic (assuming two values: value1 and value2)
						if (paramIndex == 0) {
							queryStr += " e." + columnSearch.getColumnName() + " BETWEEN :value1" + paramIndex + " AND :value2" + paramIndex;
						} else {
							queryStr += " AND e." + columnSearch.getColumnName() + " BETWEEN :value1" + paramIndex + " AND :value2" + paramIndex;
						}
						paramIndex++;
					} else {
						// Handle LIKE logic for other columns
						if (paramIndex == 0) {
							queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
						} else {
							queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
						}
						paramIndex++;
					}
					hasSearchCriteria = true;
				}
			}

			// If no search criteria, return empty result
			if (!hasSearchCriteria) {
				//System.out.println("No search criteria provided. Returning empty result.");
				return new ArrayList<>().size();
			}

			//System.out.println("QUERY STRING: " + queryStr);

			// Create the typed query
			TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

			// Set parameters for the LIKE and BETWEEN searches
			paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					// Log parameter setting
					if ("BETWEEN".equalsIgnoreCase(columnSearch.getSearchType())) {
						// Set parameters for BETWEEN range
						typedQuery.setParameter("value1" + paramIndex, columnSearch.getFromDate());
						typedQuery.setParameter("value2" + paramIndex, columnSearch.getToDate());
					} else {
						// Set parameters for LIKE
						//System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");
						typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
					}
					paramIndex++;  // Increment paramIndex for each parameter
				}
			}

			// Get total count of results for pagination (this could be optimized)
			String countQueryStr = "SELECT count(e) " + queryStr;
			//System.out.println("Total count: " + countQueryStr);

			// Pagination logic


			// Execute the query and return the results
			return typedQuery.getResultList().size();
		} catch (Exception e) {
			System.err.println("Error occurred while executing the query: " + e.getMessage());
			e.printStackTrace();
			throw e;  // Rethrow the exception for further handling or logging
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}

	public <T> List<T> findAllByColums(Class<T> entityClass, String column, String value) {
		try {
			long result = 0L;

			// Create the paginated query
			TypedQuery<T> typedQuery = this.entityManager.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e where e."+column+" =:searchText", entityClass);
			typedQuery.setParameter("searchText",value);

			return typedQuery.getResultList();
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}

	public <T> List<T> getPaginationByLimit(Class<T> entityClass, int pageNo, int perPage) {
	        try {
	            long result = 0L;
	            
	            // Get the total count of records in the entity table
	            String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e";
	            result = ((Long) this.entityManager.createQuery(countQuery).getSingleResult()).longValue();
	            //System.out.println("Total count: " + result);
	            
	            // Create the paginated query
	            TypedQuery<T> typedQuery = this.entityManager.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass);
	            
	            int firstResult = (pageNo - 1) * perPage;
	            typedQuery.setFirstResult(firstResult);
	            typedQuery.setMaxResults(perPage);
	            
	            // Return the paginated results
	            return typedQuery.getResultList();
	        } finally {
	            if (this.entityManager.isOpen()) {
	                this.entityManager.close();
	            }
	        }
	    }
	public <T> List<T> getListByGroupSearchAndColumnValueInt(Class<T> entityClass, GroupSearchDTO groupSearchDTO,String columnName,int valueInt) {
		try {
			int pageNo = groupSearchDTO.getPageNo();
			int perPage = groupSearchDTO.getPerPage();
			String queryStr = "from " + entityClass.getSimpleName() + " e where "+columnName+" = "+valueInt+" and ";
			int paramIndex = 0;

			// Dynamically build the query string based on provided search criteria
			boolean hasSearchCriteria = false;
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					if (paramIndex == 0) {
						queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
					} else {
						queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
					}
					paramIndex++;
					hasSearchCriteria = true;
				}
			}

			// If no search criteria, return empty result
			if (!hasSearchCriteria) {
				//System.out.println("No search criteria provided. Returning empty result.");
				return new ArrayList<>();
			}

			//System.out.println("QUERY STRING: " + queryStr);

			// Create the typed query
			TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

			// Set parameters for the LIKE searches
			paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					// Log parameter setting
					//  //System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");

					// Ensure parameter is being set correctly for LIKE clause
					typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
					paramIndex++;  // Increment paramIndex for each parameter
				}
			}

			// Get total count of results for pagination (this could be optimized)
			String countQueryStr = "SELECT count(e) " + queryStr;
			System.out.println("Total count: " + typedQuery.getResultList().size());




			// Pagination logic
			int firstResult = (pageNo - 1) * perPage;
			int maxResults = perPage;

			// Set pagination for the query
			typedQuery.setFirstResult(firstResult);
			typedQuery.setMaxResults(maxResults);

			// Execute the query and return the results
			return typedQuery.getResultList();
		} catch (Exception e) {
			System.err.println("Error occurred while executing the query: " + e.getMessage());
			e.printStackTrace();
			throw e;  // Rethrow the exception for further handling or logging
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}
	 public <T> List<T> getListByGroupSearch(Class<T> entityClass, GroupSearchDTO groupSearchDTO) {
		    try {
		        int pageNo = groupSearchDTO.getPageNo();
		        int perPage = groupSearchDTO.getPerPage();
		        String queryStr = "from " + entityClass.getSimpleName() + " e where ";
		        int paramIndex = 0;

		        // Dynamically build the query string based on provided search criteria
		        boolean hasSearchCriteria = false;
		        for (Column columnSearch : groupSearchDTO.getColumns()) {
		            if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
		                if (paramIndex == 0) {
		                    queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
		                } else {
		                    queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
		                }
		                paramIndex++;
		                hasSearchCriteria = true;
		            }
		        }

		        // If no search criteria, return empty result
		        if (!hasSearchCriteria) {
		            //System.out.println("No search criteria provided. Returning empty result.");
		            return new ArrayList<>();
		        }

		        System.out.println("QUERY STRING: " + queryStr);

		        // Create the typed query
		        TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

		        // Set parameters for the LIKE searches
		        paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
		        for (Column columnSearch : groupSearchDTO.getColumns()) {
		            if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
		                // Log parameter setting
		              //  //System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");
		                
		                // Ensure parameter is being set correctly for LIKE clause
		                typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
		                paramIndex++;  // Increment paramIndex for each parameter
		            }
		        }
				System.out.println("QUERY STRING: " + typedQuery.toString());
		        // Get total count of results for pagination (this could be optimized)
		        String countQueryStr = "SELECT count(e) " + queryStr;
		        System.out.println("Total count: " + typedQuery.getResultList().size());
		        
		        
		     
		        
		        // Pagination logic
		        int firstResult = (pageNo - 1) * perPage;
		        int maxResults = perPage;

		        // Set pagination for the query
		        typedQuery.setFirstResult(firstResult);
		        typedQuery.setMaxResults(maxResults);
		   
		        // Execute the query and return the results
		        return typedQuery.getResultList();
		    } catch (Exception e) {
		        System.err.println("Error occurred while executing the query: " + e.getMessage());
		        e.printStackTrace();
		        throw e;  // Rethrow the exception for further handling or logging
		    } finally {
		        if (this.entityManager.isOpen()) {
		            this.entityManager.close();
		        }
		    }
		}

	 public <T> int getCountByGroupSearch(Class<T> entityClass, GroupSearchDTO groupSearchDTO) {
	        int totalCount = 0;
	        try {
		        int pageNo = groupSearchDTO.getPageNo();
		        int perPage = groupSearchDTO.getPerPage();
		        String queryStr = "from " + entityClass.getSimpleName() + " e where ";
		        int paramIndex = 0;

		        // Dynamically build the query string based on provided search criteria
		        boolean hasSearchCriteria = false;
		        for (Column columnSearch : groupSearchDTO.getColumns()) {
		            if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
		                if (paramIndex == 0) {
		                    queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
		                } else {
		                    queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
		                }
		                paramIndex++;
		                hasSearchCriteria = true;
		            }
		        }

		        // If no search criteria, return empty result
		        if (!hasSearchCriteria) {
		            //System.out.println("No search criteria provided. Returning empty result.");
		            return 0;
		        }

		        //System.out.println("QUERY STRING: " + queryStr);

		        // Create the typed query
		        TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

		        // Set parameters for the LIKE searches
		        paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
		        for (Column columnSearch : groupSearchDTO.getColumns()) {
		            if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
		                // Log parameter setting
		                //System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");
		                
		                // Ensure parameter is being set correctly for LIKE clause
		                typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
		                paramIndex++;  // Increment paramIndex for each parameter
		            }
		        }

		        // Get total count of results for pagination (this could be optimized)
		        String countQueryStr = "SELECT count(e) " + queryStr;
		        //System.out.println("Total count: " + countQueryStr);
		        
		        
		     
		        
		        // Pagination logic

		   
		        // Execute the query and return the results
		        totalCount= typedQuery.getResultList().size();

				////System.out.println(" SIZE "+typedQuery.getResultList());
		    } catch (Exception e) {
		        System.err.println("Error occurred while executing the query: " + e.getMessage());
		        e.printStackTrace();
		        throw e;  // Rethrow the exception for further handling or logging
		    } finally {
		        if (this.entityManager.isOpen()) {
		            this.entityManager.close();
		        }
		    }
	        return totalCount;
	    }

	public <T> int getCountByGroupSearchAndColumnValueInt(Class<T> entityClass, GroupSearchDTO groupSearchDTO,String columName,int valueint) {
		int totalCount = 0;
		try {
			int pageNo = groupSearchDTO.getPageNo();
			int perPage = groupSearchDTO.getPerPage();
			String queryStr = "from " + entityClass.getSimpleName() + " e where  "+columName+" = "+valueint+" and ";
			int paramIndex = 0;

			// Dynamically build the query string based on provided search criteria
			boolean hasSearchCriteria = false;
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					if (paramIndex == 0) {
						queryStr += " e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
					} else {
						queryStr += " AND e." + columnSearch.getColumnName() + " LIKE :searchText" + paramIndex;
					}
					paramIndex++;
					hasSearchCriteria = true;
				}
			}

			// If no search criteria, return empty result
			if (!hasSearchCriteria) {
				//System.out.println("No search criteria provided. Returning empty result.");
				return 0;
			}

			//System.out.println("QUERY STRING: " + queryStr);

			// Create the typed query
			TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr, entityClass);

			// Set parameters for the LIKE searches
			paramIndex = 0;  // Reset paramIndex to 0 before setting parameters
			for (Column columnSearch : groupSearchDTO.getColumns()) {
				if (columnSearch.getValue() != null && !columnSearch.getValue().trim().isEmpty()) {
					// Log parameter setting
					//System.out.println("Setting parameter: searchText" + paramIndex + " = %" + columnSearch.getValue() + "%");

					// Ensure parameter is being set correctly for LIKE clause
					typedQuery.setParameter("searchText" + paramIndex, "%" + columnSearch.getValue() + "%");
					paramIndex++;  // Increment paramIndex for each parameter
				}
			}

			// Get total count of results for pagination (this could be optimized)
			String countQueryStr = "SELECT count(e) " + queryStr;
			//System.out.println("Total count: " + countQueryStr);




			// Pagination logic


			// Execute the query and return the results
			totalCount= typedQuery.getResultList().size();

			////System.out.println(" SIZE "+typedQuery.getResultList());
		} catch (Exception e) {
			System.err.println("Error occurred while executing the query: " + e.getMessage());
			e.printStackTrace();
			throw e;  // Rethrow the exception for further handling or logging
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
		return totalCount;
	}


	public <T> List<T> getPaginationByLimitWithStatus(Class<T> entityClass, int pageNo, int perPage, String column,
			String value) {
		// TODO Auto-generated method stub
		  try {
	            long result = 0L;
	            
	            // Get the total count of records in the entity table
	            String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e where e."+column+"=:searchText";
	            result = ((Long) this.entityManager.createQuery(countQuery).setParameter("searchText", value).getSingleResult());
	            System.out.println("Total count: " + countQuery);
	            
	            // Create the paginated query
	            TypedQuery<T> typedQuery = this.entityManager.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e  where e."+column+"=:searchText", entityClass);
	            
	            int firstResult = (pageNo - 1) * perPage;
	            typedQuery.setParameter("searchText", value);
	            typedQuery.setFirstResult(firstResult);
	            typedQuery.setMaxResults(perPage);
	            
	            // Return the paginated results
	            return typedQuery.getResultList();
	        } finally {
	            if (this.entityManager.isOpen()) {
	                this.entityManager.close();
	            }
	        }
	}
	public <T> List<T> getPaginationByLimitWithColumnInt(Class<T> entityClass, int pageNo, int perPage, String column,
													  int value) {
		// TODO Auto-generated method stub
		try {
			long result = 0L;

			// Get the total count of records in the entity table
			String countQuery = "SELECT count(*) FROM " + entityClass.getSimpleName() + " e where e."+column+"=:searchText";
			result = ((Long) this.entityManager.createQuery(countQuery).setParameter("searchText", value).getSingleResult());
			System.out.println("Total count: " + countQuery);

			// Create the paginated query
			TypedQuery<T> typedQuery = this.entityManager.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e  where e."+column+"=:searchText", entityClass);

			int firstResult = (pageNo - 1) * perPage;
			typedQuery.setParameter("searchText", value);
			typedQuery.setFirstResult(firstResult);
			typedQuery.setMaxResults(perPage);

			// Return the paginated results
			return typedQuery.getResultList();
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}



	public <T> int getCountByMultipleColum(Class<T> entityClass, List<Column> columnList) {
		// Prepare the base query
		StringBuilder countQuery = new StringBuilder("SELECT count(*) FROM " + entityClass.getSimpleName() + " e WHERE ");

		// Dynamically build the WHERE clause based on the column-value pairs in the map
		int index = 0;
		for (Column column:columnList ) {
			if (index > 0) {
				countQuery.append(" AND ");  // Add "AND" between multiple conditions
			}
			countQuery.append("e." + column.getColumnName() + " = :searchText" + index);
			index++;
		}

		// Create the query with dynamic parameters
	Query query = this.entityManager.createQuery(countQuery.toString());

		// Set parameters dynamically
		index = 0;
		for (Column column:columnList) {
			query.setParameter("searchText" + index, column.getValue());
			index++;
		}

		// Execute the query and get the count
		long result = (Long) query.getSingleResult();
		//System.out.println("Total count: " + result);

		return (int) result;
	}




	public <T> List<T> getListByMultipleColum(Class<T> entityClass, Map<String, String> columns) {
		try {
			// Start building the query string
			StringBuilder queryStr = new StringBuilder("SELECT e FROM " + entityClass.getSimpleName() + " e WHERE ");

			// Iterate over the map to build the dynamic query with multiple conditions
			boolean first = true;
			for (Map.Entry<String, String> entry : columns.entrySet()) {
				if (!first) {
					queryStr.append(" AND ");
				}
				queryStr.append("e.").append(entry.getKey()).append(" = :").append(entry.getKey());
				first = false;
			}

			// Create the query
			TypedQuery<T> typedQuery = this.entityManager.createQuery(queryStr.toString(), entityClass);

			// Set the parameters dynamically
			for (Map.Entry<String, String> entry : columns.entrySet()) {
				typedQuery.setParameter(entry.getKey(), entry.getValue());
			}

			// Return the result list
			return typedQuery.getResultList();
		} finally {
			if (this.entityManager.isOpen()) {
				this.entityManager.close();
			}
		}
	}

}
