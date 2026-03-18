package kr.dbas.psychologyvrsocket.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface SocketMapper {
    
	public Map<String, Object> selectSocketSession(Map<String, Object> map);
	
	public int selectCheckSerialNumber(Map<String, Object> param);
	
    public int insertSocketSession(Map<String, Object> param);
    
    public int updateSocketSession(Map<String, Object> param);

    public int deleteSocketSession(Map<String, Object> param);

	public void saveCheckHistory(Map<String, Object> param);    

    
}
