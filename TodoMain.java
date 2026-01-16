import java.util.ArrayList;
import java.util.Scanner;

// 할 일 데이터를 저장할 그릇 (클래스)
class Todo {
    int id;             // 번호
    String work;        // 할 일 내용
    boolean isFinished; // 끝났는지 여부

    // 생성자
    public Todo(int id, String work) {
        this.id = id;
        this.work = work;
        this.isFinished = false; // 처음엔 안 끝난 상태로 시작
    }
}

public class TodoMain {
    public static void main(String[] args) {
        
        // 키보드 입력을 받기 위해 스캐너 준비
        Scanner sc = new Scanner(System.in);
        
        // 데이터들을 담아둘 리스트 생성
        ArrayList<Todo> list = new ArrayList<>();
        
        // 게시물 번호를 매기기 위한 변수 (1번부터 시작)
        int count = 1;

        // 프로그램이 꺼지지 않고 계속 돌도록 무한루프 시작
        while (true) {
            System.out.println("\n=========================");
            System.out.println("1.목록  2.등록  3.수정  4.삭제  0.종료");
            System.out.println("=========================");
            System.out.print("명령어 입력 >> ");

            // 메뉴 번호 입력받기
            String menu = sc.nextLine();

            // 0번 누르면 반복문 탈출(종료)
            if (menu.equals("0")) {
                System.out.println("프로그램을 끕니다.");
                break;
            }

            // 1. 목록 조회 (Read)
            if (menu.equals("1")) {
                // 리스트에 아무것도 없으면 안내 메시지
                if (list.size() == 0) {
                    System.out.println("등록된 할 일이 없어요.");
                } else {
                    // 리스트에 있는 것들 하나씩 꺼내서 보여주기
                    for (int i = 0; i < list.size(); i++) {
                        Todo t = list.get(i);
                        // 완료 여부에 따라 표시 다르게 하기
                        String state = "";
                        if (t.isFinished == true) {
                            state = "[완료]";
                        } else {
                            state = "[진행중]";
                        }
                        // 화면에 출력
                        System.out.println(t.id + "번 " + state + " " + t.work);
                    }
                }
            }
            
            // 2. 할 일 등록 (Create)
            else if (menu.equals("2")) {
                System.out.print("할 일을 입력하세요: ");
                String content = sc.nextLine(); // 내용 입력받음
                
                // 새 할 일 객체 만들기 (번호는 현재 count값 사용)
                Todo newTodo = new Todo(count, content);
                
                // 리스트에 추가
                list.add(newTodo);
                
                // 다음 번호를 위해 카운트 1 증가
                count++; 
                System.out.println("등록되었습니다!");
            }

            // 3. 수정 (Update) - 완료 처리
            else if (menu.equals("3")) {
                System.out.print("완료할 번호를 입력하세요: ");
                // 숫자로 변환 (입력 오류 방지용 try-catch는 뺐음)
                int num = Integer.parseInt(sc.nextLine());
                
                boolean isFound = false; // 찾았는지 체크하는 변수

                // 리스트를 돌면서 해당 번호 찾기
                for (int i = 0; i < list.size(); i++) {
                    Todo t = list.get(i);
                    // 번호가 일치하면
                    if (t.id == num) {
                        // 상태를 반대로 뒤집음 (true <-> false)
                        t.isFinished = !t.isFinished;
                        System.out.println("상태가 변경되었습니다.");
                        isFound = true; // 찾았다고 표시
                        break; // 더 찾을 필요 없으니 반복문 종료
                    }
                }
                
                // 못 찾았으면 안내
                if (isFound == false) {
                    System.out.println("그 번호는 없는 번호입니다.");
                }
            }

            // 4. 삭제 (Delete)
            else if (menu.equals("4")) {
                System.out.print("삭제할 번호를 입력하세요: ");
                int num = Integer.parseInt(sc.nextLine());
                
                boolean isRemoved = false; // 삭제했는지 체크

                // 리스트 돌면서 삭제할 녀석 찾기
                for (int i = 0; i < list.size(); i++) {
                    Todo t = list.get(i);
                    if (t.id == num) {
                        list.remove(i); // 리스트에서 제거
                        System.out.println("삭제했습니다.");
                        isRemoved = true;
                        break; 
                    }
                }

                if (isRemoved == false) {
                    System.out.println("지울 번호를 못 찾았습니다.");
                }
            }
            
            // 1,2,3,4,0 아닌 엉뚱한 거 눌렀을 때
            else {
                System.out.println("잘못 입력했습니다. 다시 해주세요.");
            }
        }
    }
}