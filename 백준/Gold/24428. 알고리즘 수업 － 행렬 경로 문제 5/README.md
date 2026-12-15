# [Gold IV] 알고리즘 수업 - 행렬 경로 문제 5 - 24428 

[문제 링크](https://acmicpc.net/problem/24428) 

### 성능 요약

메모리: 150884 KB, 시간: 539 ms, 언어: Java 8

### 분류

다이나믹 프로그래밍

### 제출 일자

2026년 12월 15일 21:56:02

### 문제 설명

<p>오늘도 서준이는 동적 프로그래밍&nbsp;수업 조교를 하고 있다.&nbsp;아빠가 수업한&nbsp;내용을 학생들이 잘 이해했는지 문제를 통해서 확인해보자.</p>

<p>양의 정수로 이루어진&nbsp;<em>n</em>&nbsp;×&nbsp;<em>n</em>&nbsp;행렬&nbsp;<em>m</em>이 주어진다. 행렬의 왼쪽 위에서 시작해 한 칸씩 이동해 오른쪽 아래까지 도달한다. 이 과정에서 방문한 칸에 있는 수들을 더한 값이 이 경로의 합이다. 이동 규칙은 다음과 같다.</p>

<ul>
<li>오른쪽이나 아래쪽으로만 이동할 수 있다.</li>
<li>왼쪽, 위쪽, 대각선 이동은 허용하지 않는다.</li>
</ul>

<p>행렬의 원소 (1, 1)에서 (<em>n</em>,&nbsp;<em>n</em>)으로 이동하는 모든 경로의 점수 중 가장 높은 점수를 구하는 행렬 경로 문제 의사코드는 아래와&nbsp;같다.&nbsp;출발 원소 (1, 1)에서 출발해서&nbsp;<em>P</em>개의 중간 원소&nbsp;중 <strong>적어도&nbsp;세&nbsp;개의 원소</strong>를 반드시 거친 후 도착 원소 (<em>n</em>,&nbsp;<em>n</em>)에 도달하는 가장 높은 점수를 구해서 우리 서준이를 도와주자.</p>

<p>행렬 경로 문제&nbsp;동적 프로그래밍 의사 코드는&nbsp;다음과 같다.</p>

<pre>matrix_path(m[][], n) {  # (1, 1)에서 (n, n)에 이르는 최고 점수를 구한다.
    for i &lt;- 0 to n
&nbsp;       d[i, 0] &lt;- 0;
&nbsp;   for j &lt;- 1 to n
&nbsp;       d[0, j] &lt;- 0;
&nbsp;   for i &lt;- 1 to n
&nbsp;       for j &lt;- 1 to n
&nbsp;           d[i, j] &lt;- m<sub>ij</sub> + max(d[i - 1, j], d[i, j - 1]);
&nbsp;   return d[n, n];
}</pre>

### 입력 

 <p>첫째 줄에 행렬의 크기&nbsp;<i>n</i>(5&nbsp;≤&nbsp;<em>n</em>&nbsp;≤ 1,000)이&nbsp;주어진다.</p>

<p>그 다음&nbsp;<em>n</em>개의 줄에는 각 줄마다 행렬의 각 행을 나타내는&nbsp;<em>n</em>개의 정수가 한 개의 빈 칸을 사이에 두고 주어진다.&nbsp;각 칸에 들어가는 값은 1 이상 100,000 이하이다.</p>

<p>그 다음 줄에&nbsp;<em>P</em>가 주어진다. (3 ≤&nbsp;<em>P</em>&nbsp;≤ min(100,&nbsp;<em>n</em>))</p>

<p>그 다음&nbsp;<i>P</i>개의 줄에는 각 줄마다 서로 다른 중간&nbsp;원소의&nbsp;행 번호&nbsp;<em>r<sub>i</sub></em>와<em>&nbsp;</em>열 번호&nbsp;<em>c<sub>i</sub></em>가 주어진다.(1&nbsp;≤&nbsp;<em>r<sub>i</sub>, c<sub>i</sub></em>&nbsp;≤ <em>n</em>, (<em>r<sub>i</sub>, c<sub>i</sub></em>) ≠ (1, 1), (<em>r<sub>i</sub>, c<sub>i</sub></em>) ≠ (<em>n</em>,&nbsp;<em>n</em>))</p>

### 출력 

 <p>출발 원소 (1, 1)에서 출발해서&nbsp;<em>P</em>개의 중간 원소&nbsp;중 적어도&nbsp;세 개의&nbsp;원소를 반드시 거친 후 도착 원소 (<em>n</em>,&nbsp;<em>n</em>)에 도달하는 가장 높은 점수를 출력한다.&nbsp;도착 원소 (<em>n</em>,&nbsp;<em>n</em>)에 도달할 수 없는 경우 -1을&nbsp;출력한다.</p>

