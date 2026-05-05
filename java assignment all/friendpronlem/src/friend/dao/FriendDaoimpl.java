package friend.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import friend.model.Friend;

public class FriendDaoimpl implements FriendDao{
static Map<Integer,Friend>vmap;
static{
	vmap= new HashMap<>();
	vmap.put (12,new Friend(12,"dhiraj","kadam","khokho","read","write","75647748","dhirsj2@1234",LocalDate.of(2322, 5, 04),"hdjjd jeie eeje "));
	
	
}
@Override
public List getall() {
	List<Friend> vlist=new ArrayList<>(vmap.values());
	vlist.forEach(System.out::println);
	return vlist;
}
@Override
public boolean getid(int id) {
	List<Friend> vlist=new ArrayList<>();
	vlist.forEach(System.out::println);
	return vlist != null;
}
	
	
	
	
	
	
}
