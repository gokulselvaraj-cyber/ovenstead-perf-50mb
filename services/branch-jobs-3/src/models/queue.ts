export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Queue {
  id: string;
  riskBand: string;
  branchCode: string;
  feeAmount?: number;
  amount: number;
  externalId: string;
  currency?: string;
  approvedBy: string;
  customerId: string;
  ratePercent?: number;
  dueDate: string;
  createdAt: string;
  updatedAt?: string;
  accountId: string;
  reference: string;
  active?: boolean;
  productCode: string;
  term: number;
  channel?: string;
  score: number;
  note: string;
  attempts?: number;
  limitAmount: number;
  region: string;
  reasonCode?: string;
  expiryDate: string;
  priority: number;
  effectiveDate?: string;
  status: string;
}
