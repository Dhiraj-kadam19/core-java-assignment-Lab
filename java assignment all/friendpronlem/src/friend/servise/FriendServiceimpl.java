package friend.servise;



import java.util.ArrayList;
import java.util.List;

import friend.dao.FriendDao;
import friend.dao.FriendDaoimpl;
import friend.model.Friend;

public class FriendServiceimpl implements FriendServise {
private FriendDao vdao;
	public FriendServiceimpl() {
		
		vdao=new FriendDaoimpl();
	}
	@Override
	public List displayall() {
	
		return vdao.getall();
	}
	@Override
	public boolean getid(int id) {
		// TODO Auto-generated method stub
		return vdao.getid(id);
	}
	
}
