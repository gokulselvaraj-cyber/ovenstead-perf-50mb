export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Alert {
  id: string;
  reference: string;
  priority: number;
  accountId?: string;
  term: number;
  ratePercent: number;
  note?: string;
  riskBand: string;
  dueDate: string;
  branchCode?: string;
  limitAmount: number;
  status: string;
  currency?: string;
  customerId: string;
  effectiveDate: string;
  score?: number;
  externalId: string;
  createdAt: string;
  updatedAt?: string;
  productCode: string;
  region: string;
  reasonCode?: string;
  amount: number;
  attempts: number;
  active?: boolean;
  approvedBy: string;
  expiryDate: string;
  feeAmount?: number;
  channel: string;
}
