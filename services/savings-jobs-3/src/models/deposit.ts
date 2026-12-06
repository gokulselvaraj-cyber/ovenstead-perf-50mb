export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Deposit {
  id: string;
  branchCode: string;
  accountId: string;
  active?: boolean;
  customerId: string;
  ratePercent: number;
  reference?: string;
  channel: string;
  score: number;
  riskBand?: string;
  createdAt: string;
  term: number;
  note?: string;
  amount: number;
  feeAmount: number;
  approvedBy?: string;
  priority: number;
  reasonCode: string;
  currency?: string;
  limitAmount: number;
  attempts: number;
  effectiveDate?: string;
  expiryDate: string;
  dueDate: string;
  externalId?: string;
  updatedAt: string;
  status: string;
  productCode?: string;
  region: string;
}
