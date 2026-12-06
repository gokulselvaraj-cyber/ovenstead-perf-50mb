export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface ContactAttempt {
  id: string;
  approvedBy: string;
  attempts: number;
  priority?: number;
  score: number;
  riskBand: string;
  externalId?: string;
  accountId: string;
  productCode: string;
  ratePercent?: number;
  effectiveDate: string;
  limitAmount: number;
  currency?: string;
  term: number;
  amount: number;
  branchCode?: string;
  dueDate: string;
  updatedAt: string;
  reference?: string;
  reasonCode: string;
  active: boolean;
  customerId?: string;
  expiryDate: string;
  createdAt: string;
  region?: string;
  feeAmount: number;
  note: string;
  channel?: string;
  status: string;
}
