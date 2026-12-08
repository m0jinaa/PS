# [Gold I] 견제 미로찾기 - 27741 

[문제 링크](https://acmicpc.net/problem/27741) 

### 성능 요약

메모리: 132188 KB, 시간: 1320 ms, 언어: Java 8, 점수: 100점

### 분류

다이나믹 프로그래밍, 게임 이론, 수학, 정수론

### 제출 일자

2026년 12월 08일 21:14:10

### 문제 설명

<p>$N \times N$ 크기의 격자로 표현되는 미로가 있다. 미로의 좌상단은 $(1,1)$이며 우하단은 $(N,N)$이다. $0$은 이동할 수 있는 길, $1$은 이동할 수 없는 벽이 있는 칸을 의미한다. 초기에 하나의 게임 말이 $(1,1)$에 위치해있다. 건이와 준성이는 번갈아가면서 다음 두 개의 행동 중 하나를 취할 수 있다.</p>

<ol>
<li>게임 말을 $x$ 또는 $y$ 좌표가 증가하는 방향으로 $1$ 이상 $K$ 이하만큼 한 방향으로만 이동한다. 벽이 있는 칸에 도착하거나, 벽을 통과하여 이동할 수 없다.</li>
<li>$K$를 $K$보다 작은 $K$의 양의 약수 중 하나로 변경한다.</li>
</ol>

<p>자신의 차례에 아무 행동도 할 수 없는 사람이 패배한다. 게임은 건이부터 시작하며 두 사람이 최선을 다해 게임을 진행했을 때, 누가 이길지 구하시오.</p>

### 입력 

 <p>첫 번째 줄에 $N$, $K$가 공백으로 구분되어 주어진다.</p>

<p>두 번째 줄부터 $N$개의 줄에 미로의 정보가 공백으로 구분되어 주어진다.</p>

### 출력 

 <p>건이가 이긴다면 $1$, 준성이가 이긴다면 $0$을 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>40</td><td class="subtask-body"><p>$K = 1$</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>60</td><td class="subtask-body"><p>추가적인 제약 조건이 없다.</p>
</td></tr></tbody></table></div>

